# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## What this is

An IntelliJ Platform plugin (Java 17, Gradle, `org.jetbrains.intellij` 1.17.3) that uploads the Groovy file in the
active editor to a Hubitat hub as an app, device driver or library. It talks to the hub's *web IDE* HTTP endpoints directly —
there is no official API — so requests imitate a browser/HttpClient (cookies, `Referer`, `Origin`, `User-Agent`).

## Commands

```bash
./gradlew build              # compile + build plugin jar into build/libs/
./gradlew runIde             # launch a sandbox IntelliJ (build/idea-sandbox) with the plugin installed
./gradlew buildPlugin        # distributable zip in build/distributions/
./gradlew test               # unit tests (also run by build; NOT by buildPlugin)
./gradlew test --tests '*HubitatSourceTest*'   # one test class
```

`scripts/build.sh` runs `./gradlew buildPlugin` and moves the resulting zip to `~/Downloads` (this zip, not the bare
jar in `build/libs`, is what gets installed from disk or uploaded to Marketplace — it bundles Gson). `scripts/run.sh`
is a thin wrapper that calls `gradlew`, not `./gradlew` (assumes a `gradlew` on PATH).

**Gradle must not run on a Microsoft OpenJDK build** (`ms-17.*`, which IntelliJ offers to download): `instrumentCode`
runs Ant's `Javac2`, and Ant has a legacy code path for vendor "Microsoft" that fails with
`<java.home>/Packages does not exist`. It only shows up when Java sources changed (otherwise the task is up to date).
Point `JAVA_HOME` / IntelliJ's *Gradle JVM* at JBR, Temurin, etc. CI (Temurin) is unaffected.

`scripts/change-notes.sh` prints the HTML "What's New" from commit subjects since the previous release tag; CI passes it
via `-PchangeNotesFile=...`. Commit subjects therefore become user-visible release notes. Commits that users
shouldn't see (CI, tests, build, docs) start with `ci:`, `test:`, `build:`, `docs:` or `chore:` and are left out;
keep a mixed commit's subject to its user-facing part. The GitHub release also lists merged PR titles
(`generate_release_notes`), so PR titles are user-visible too.

### Tests

JUnit 5 unit tests cover the source parsing: `HubitatSource`, `AppTypeDetector`, `HubitatInputs`, `HubitatCallbacks`,
`GroovyText`, `HubDocs` and hub addresses, which are pure functions with no IntelliJ classes (keep them that way, or
they can't be unit tested). Code completion is
covered by `HubitatCompletionTest`, an IntelliJ platform test (`BasePlatformTestCase`, JUnit 3 style, run through
the vintage engine) that loads the plugin and the Groovy plugin in a headless IDE and checks what resolves (plus named
arguments and the unused-method check); `HubDocsDocumentationTest` does the same for Quick Documentation from hub docs,
using the sample docs in `src/test/resources/hub-docs/`. Network calls (including login and HTTPS), the dialog and
settings are untested; check those against a real hub with `runIde`. Sample files with the known traps
(the `[name: "Netflix"]` map, misleading comments, app keys copied into a driver) are in
`src/test/resources/samples/`. When a detection or parsing bug is fixed, add the case that broke as a test.

`.github/workflows/test.yml` runs `./gradlew build` (compile + tests) on every pull request and uploads the HTML
test report when it fails. The release workflow also runs `./gradlew test` before `buildPlugin`, so a failing test
blocks a release. There is no lint task beyond `javac`.

### Debugging

Runtime logging goes through slf4j (provided by the IntelliJ platform). To see it, enable trace logging in the target
IDE via *Help → Diagnostic Tools → Debug → Log Settings…* with `com.jpage4500.hubitat:trace:separate`, which routes
output to its own `idea_com.jpage4500.hubitat.log`. `scripts/logs.sh` tails that file (paths are hardcoded for this
machine's IDE version).

### Versioning / release

`version` is generated in `build.gradle` from the build timestamp (`yy.M.d-Hmm`) — do not hand-edit it. Pushing to
`main` triggers `.github/workflows/release.yml`, which builds, reads the version from `gradlew properties`, and
creates a GitHub release with `build/distributions/hubitat-intellij-plugin-*.zip`. CI passes `-PpluginVersion=...` so
every gradle invocation uses one version. If the `JETBRAINS_PUBLISH_TOKEN` secret is set, it also runs `publishPlugin` to
JetBrains Marketplace.

The Marketplace overview page is the `<description>` in `plugin.xml`, taken from the latest uploaded version, so it
changes when a release with a new description is published. Keep it in step with the README's feature list.

`sinceBuild` (233.0; `untilBuild` is deliberately unset — no upper bound) and the target IDE version live in `build.gradle`'s `intellij`/`patchPluginXml`
blocks, not in `plugin.xml`.

## Architecture

No tool window; the only services are the persisted settings, `HubDocsService` and `HubitatStubsLoader`. `plugin.xml` registers:
- Code completion, in `hubitat-groovy.xml`: loaded only when the Groovy plugin is (`<depends optional="true">`), so
  install still works in IDEs without it. See *Code completion* below.
- `HubitatAction` ("Install to Hubitat", added to `MainToolbarRight`) — always opens the dialog.
- `HubitatQuickAction` ("Quick Install to Hubitat", in no group, no default shortcut — meant to be bound in
  *Keymap*) — same class with `quickInstall = true`: skips the dialog when hub IP + type are already known.
- `HubitatSettingsState` (application service) and `HubitatConfigurable` (*Settings → Tools → Hubitat*: the saved
  hubs with their HTTPS/login options, edited in `HubEditDialog`; the code completion and hub docs switches).
- A `Hubitat` notification group, used for quick install results.

`HubitatAction.actionPerformed` is the whole flow:

1. **Detect** — reads the selected editor's `Document` text. `HubitatSource.parseHeader()` locates `definition` + `(`
   (else a library's `library(`) and returns the balanced paren contents; neither means it's not a Hubitat file. A
   `library(..)` block makes it a `CodeType.LIBRARY`, skipping step 2. It works on
   `GroovyText.blankComments()` copies, which replace comments (and optionally string contents) with spaces while
   keeping the length, so an index found in one lines up with the others. It searches a copy with comments and string
   contents blanked, so a commented-out sample `definition(...)`, `definition(` inside a string, or parens in a value
   can't fool it. It returns the block from a copy with only comments blanked, so a stale `// name: "Old"` line
   inside the block is ignored. **Every lookup is scoped**, and that scoping is load-bearing:
   - `name`/`namespace` are read **only from inside the `definition(...)` block**. Scanning the whole file finds
     unrelated Groovy map keys — `[name: "Netflix"]` in a `@Field` map above `metadata` used to win, so the plugin
     looked up the wrong driver and installed a duplicate.
   - `hub`/`type`/`id` are read **only from comment lines** (`//`, `*`, `/*`), preferring the
     `// hubitat start … // hubitat end` block when present, so code like `[id: 5]` can't be mistaken for a hub id.
     Without that block the key must come first in the comment: `// reported by the hub: [bytes, at]` is a sentence,
     and once became the hub address.
   - `parseValue(scope, key)` does the actual match via a cached regex, `(?<![A-Za-z0-9_])key\s*:` plus a quoted or
     bare value. The lookbehind is what stops `name` matching `fileName:`; single and double quotes both work.
2. **Classify app vs. driver** — `detectType()` (`CodeType` APP/DRIVER), first hit wins, logic in `AppTypeDetector` (pure text, no IntelliJ
   classes): `type:` comment (`app` / `device` / `driver`) → the path→isApp map cached in settings (the user's last
   pick; it sits *above* the code heuristics so a wrong guess can be corrected once in the dialog and stays
   corrected) → `fromSource()` heuristics on the code with comments and string contents stripped (`metadata {` /
   `capability "…"` ⇒ driver; `page(` / `dynamicPage(` / `section(` / `mappings {` ⇒ app; then app-only
   `definition` keys like `iconUrl:` / `parent:`) → `fromPath()`: whole words in the file name, then its folder
   (`app`, `driver`, `device`, `drivers/`…; last word wins, so "device-manager-app" is an app) → the dialog.
   Ordering matters: drivers also use `section(` in preferences and copy-paste app keys like `category:` /
   `iconUrl:` into their definitions, so the driver check runs first. Patterns must stay anchored: a bare `page`
   substring matches the namespace `jpage4500`. A path guess sets `typeGuessed`, which makes quick install open the
   dialog anyway.
3. **Prompt** — `HubitatInstallDialog` (hand-built Swing `GridBagLayout`, not a `.form`) collects the hub address
   (editable dropdown of saved hubs: IP or host name, optional port) + type (driver/app/library) and doubles as the progress/results log via `addResult()`. It does *not* close on OK: `doOKAction` delegates to an
   `InstallListener`; returning `true` disables the OK button and the background work streams status into the results
   area until `done()` flips the button to "Close".
   *Quick install* skips this step when it can: `installInBackground()` runs the same upload as a
   `Task.Backgroundable` (status bar progress) with `QuickInstallProgress` reporting the result as a notification; a
   failure's notification offers to open the dialog pre-filled with the log.
4. **Upload** — `install(InstallProgress, details)`; both the dialog and `QuickInstallProgress` implement
   `InstallProgress` (`addResult`/`done`/`failed`). The dialog path spawns a raw `new Thread(...)` because HTTP on
   the EDT would freeze the IDE. `saveSelection()` (on the EDT) copies the hub's `HubConfig` from settings into
   `DriverDetails.hubConfig`; the upload only uses that copy. With Hub Login Security set for the hub,
   `HubClient.login()` logs in first (password from `HubCredentials`, the IDE's password safe). `appId` is reset on every attempt — an ID looked up on one hub is wrong on another. Everything after the
   dialog callback runs off-EDT, so `addResult`/`done`/`failed` hop back via `invokeLater` with
   `ModalityState.any()` — plain `invokeLater` would not run while the modal dialog is up. Anything else touching
   Swing from that thread must do the same (see `showWarning`).

### Hub endpoints (`HubConfig.baseUrl()`: `http://<hub>`, or `https://<hub>:8443`; auth is the `HUBSESSION` cookie)

The paths per type live in `CodeType`.

| Purpose | Request |
| --- | --- |
| Log in (Hub Login Security only) | `POST /login?loginRedirect=%2F`, form `username`, `password`, `submit=Login`; a wrong password returns the login page ("The login information you supplied was incorrect"), success sets `HUBSESSION` |
| List existing drivers / apps / libraries | `GET /hub2/userDeviceTypes`, `/hub2/userAppTypes`, `/hub2/userLibraries` → `List<UserDeviceType>` |
| Update existing | `POST /device/ideUpdate?id=N`, `/app/…`, `/library/…`, body = raw source, `text/plain; charset=UTF-8` (the body is UTF-8: declaring anything else garbles non-ASCII text) |
| Install new | `GET /driver/create` (to obtain `HUBSESSION` cookie + valid Referer), then `POST /driver/saveOrUpdateJson`, `/app/…` or `/library/…` with JSON `InstallRequest{source, version}` (no `version` for a library) |
| API docs (platform 2.5.2+, 404 before) | `GET /developer-docs/index.json`, `GET /developer-docs/<pageId>.json` (see `HubDocs`) |

Without a login, a hub with Hub Login Security answers with a 3xx redirect to its login page; `showError()` turns that
into a pointer to the hub's settings. Note the endpoint asymmetry: update uses `/device/…` while create uses `/driver/…`. Both return
`InstallResult{success, message}`. Sample captured request/response pairs are in `docs/doc_install.txt` and
`docs/doc_update.txt` — the canonical reference when an endpoint's shape is in question.

If no `id:` is in the source, `lookupAppId()` fetches the list and matches on exact `name` + `namespace`; a miss falls
through to `installApp()` rather than erroring, which is what makes "just hit Install on a brand-new file" work.

### Code completion

Hubitat's API (`log`, `sendEvent()`, `input()`, `hubitat.device.HubAction`…) comes from stubs: `.java` files in
`src/stubs/java`, compiled by the `stubs` source set only to catch mistakes, and shipped as **source** in one
resource, `/hubitat-stubs.bin` (Gradle's `stubsBundle`: with a jar entry per file, the Z-Wave stubs added over 200 KB
to the download instead of about 60). `HubitatStubs.load()` unpacks it to
`<system dir>/hubitat-stubs/stubs-<content hash>.zip`, once per version of the stubs, and opens that. Nothing is
written to the user's project, and nothing runs: no GDSL. The `com.jpage4500.hubitat.stubs` classes (`CommonApi`,
`DriverApi`, `AppApi`) aren't real Hubitat classes; their fields and methods are what a script can use without an
import. Fields become properties (`log.debug`); closures are typed `Object` so the stubs don't need Groovy.

The Z-Wave stubs are generated, don't hand-edit them: `scripts/zwave-stubs.py <dir>` reads Groovy stubs scraped from
Hubitat's docs (a `<package>/Commands.groovy` per command class version, from jtp10181) and rewrites
`hubitat/zwave/commands/**` (one class per file: the element finder looks classes up by path), `hubitat/zwave/Zwave.java`
and `com/jpage4500/hubitat/stubs/zwave/*` — what `zwave.batteryV1` returns, a factory method per command. Those
factories aren't Hubitat classes, so like the API classes they're never offered for import; their methods' named
arguments are the command's fields (`HubitatNamedArgumentProvider`). `hubitat/zwave/Command.java` is hand-written.

**Other projects must not pay for this.** The stubs are off in a project until a Hubitat file is opened in it:
`HubitatStubsLoader` (project service) then loads them on a pooled thread and fires the library event. Until then
`HubitatStubs.getRoot(project)` is null: no library to index, nothing in completion. `activate()` is called by
`HubDocsPreloader` (file opened) and `HubitatResolveScopeEnlarger` (an open file became a Hubitat one). IntelliJ asks
the class finder about classes of every library, so it checks `HubitatStubs.mayContain()` first: stubs in a new
top-level package must be added to `HubitatStubs.PACKAGES`.

It can be turned off (*Settings → Tools → Hubitat → Enable code completion*, `HubitatSettingsState.codeCompletion`)
for people with their own GDSL/stubs. Everything is gated in two places: `HubitatFileKind.of()` returns NONE and
`HubitatStubs.getRoot(project)` returns null (`getLoadedRoot()` ignores the setting). `CodeCompletionRefresh` applies
a change to open projects without a restart (`HubitatStubsLoader.settingChanged()`: library roots event,
`dropPsiCaches`, re-highlight); per-file caches depend on `CODE_COMPLETION_TRACKER`. The settings classes only use platform APIs, so they load without Groovy.

All in `completion/`:
- `HubitatFileKind` — per-file (cached) NONE / DRIVER / APP / UNKNOWN, using `parseDefinition()` and the same
  detection order as the installer; picks which API classes apply (UNKNOWN gets both).
- `HubitatStubsElementFinder` — finds stub classes/packages by path. **Required**: IntelliJ only builds its class
  index for `.java` files in project source roots, so stubs in a library are never found through the index. Same
  reason for its `StubPackage`: a plain `PsiPackageImpl` is invalid without an indexed folder, which breaks adding an
  import.
- `HubitatStubsShortNamesCache` — the stub classes by short name, for class-name completion and auto-import
  (`HubAct` → `hubitat.device.HubAction` + import). Leaves out the `com.jpage4500.hubitat.stubs` API classes.
- `HubitatResolveScopeEnlarger` — adds the stubs to the resolve scope of Hubitat files only (so imports resolve
  there and nowhere else). The element finder only answers for scopes that contain the stubs.
- `HubitatMembersContributor` (`org.intellij.groovy.membersContributor`) — offers the API classes' own fields and
  methods as members of the script class, honouring the processor's name/kind hints, plus the file's inputs.
- `HubitatInputFields` — Hubitat makes each `input` a variable (`input name: "debugLog"` → `if (debugLog)`). One
  light field per input found by `HubitatInputs` (pure text: named/positional, with/without parens; runtime names
  like `"sel_${id}"` and display-only types like `button` are skipped), typed from the input type
  (`capability.*` → `DeviceWrapper`, a `List` of them with `multiple: true`), navigating to the input's name.
- `HubitatStubsLibraryProvider` — shows the stubs under *External Libraries* so opening one is treated as library
  code.
- `HubitatNamedArgumentProvider` (`org.intellij.groovy.namedArgumentProvider`) — the keys of options maps
  (`input`, `sendEvent`, `httpGet`, `page`, `definition`…), for methods of the stub API classes only. Untyped on
  purpose: a typed descriptor type-checks the value.
- `HubitatImplicitUsageProvider` — methods the hub calls by name aren't "unused": `HubitatCallbacks` (pure text)
  lists lifecycle methods, the commands of declared capabilities (a hand-kept capability → commands table),
  `command "x"` and every identifier-like string in the code (handler names).

### Hub API docs (`docs/`)

Quick Documentation from the hub's own docs, on top of the stubs (*Settings → Tools → Hubitat*, `hubDocs`):
- `HubDocs` — pure: parses `index.json` (pages = classes, with members and one-line summaries) and page files (full
  HTML descriptions), and looks a member up by class name, following `extendsPageIds`. A field falls back to its getter
  (`log` → `getLog`). The format was taken from Hubitat's official plugin, not from a real hub: check it against a
  2.5.2+ hub before trusting a change.
- `HubDocsService` (light app service) — the default hub's docs, downloaded on a pooled thread (`refresh()`: after a
  successful install, when a Hubitat file is opened via `HubDocsPreloader`, when the settings change; at most once an
  hour per hub unless forced) and cached under `<system dir>/hubitat-docs/<hub>/`. `current()` never touches the
  network.
- `HubDocsDocumentationProvider` — `lang.documentationProvider` for JAVA, `order="first"` so it runs before the Java
  provider (the elements are the Java stubs; a global `documentationProvider` would only run after it). Returns null
  for anything that isn't a stub member or has no hub docs, so the stub Javadoc shows instead. The plugin's API classes
  map to the hub's script classes (`HubDocs.APP_CLASSES` / `DRIVER_CLASSES`).

### Supporting pieces

- `NetworkHelper` — `HttpURLConnection` wrapper with its own flat cookie store (`HUBSESSION` must survive the
  `create` → `saveOrUpdateJson` pair), gzip/deflate decoding, 5s connect / 30s read timeouts (the hub compiles before
  it answers an upload), optional trust-all HTTPS (a hub's certificate is self-signed), redirects disabled (a 302
  with no body is a normal outcome; `location` holds where it pointed). Never throws: errors come back as `HttpResponse{status:-1, body:message}`, and `body` is null
  when there was no content — check before printing it. The cookie store has no notion of host, so a fresh instance
  is created per install (`HubClient.newSession()`); reusing one across hubs would replay the wrong session.
- `HubitatSettingsState` — `PersistentStateComponent` in `HubitatPlugin.xml`; stores the last hub address (the
  default hub), the saved hubs (`hubConfigs`, `HubConfig`: address, HTTPS, login user name), and a
  `filePath → isApp` map so a file's type is remembered (libraries aren't stored: they're always detected).
  `loadState()` moves the old plain IP list (`hubs`) into `hubConfigs`. `hubList()` / `hubConfigList()` fold the
  last-used address into the list (settings from before the list existed only had that); they are deliberately not
  named `getHubs()`, which `XmlSerializer` would treat as a bean property. Passwords are never in this file:
  `HubCredentials` keeps them in the password safe, keyed by address.
- `GsonHelper` — lazily built singleton `Gson` with `LOWER_CASE_WITH_UNDERSCORES` naming and an
  `@ExcludeFromSerialization` exclusion strategy (used to keep the whole file body out of debug log lines).
- `TextUtils` — null-safe string helpers; prefer these over raw `String` methods to match surrounding code.

## Conventions

- New user-visible progress goes through `InstallProgress.addResult(...)` (never the dialog directly — quick install has none), using the existing 🔹/✅/❌ prefixes.
- Keep all network calls off the EDT.
- No `null`-returning surprises: helpers return empty collections / sentinel values instead.
