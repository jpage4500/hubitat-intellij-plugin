# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## What this is

An IntelliJ Platform plugin (Java 17, Gradle, `org.jetbrains.intellij` 1.17.3) that uploads the Groovy file in the
active editor to a Hubitat hub as an app or device driver. It talks to the hub's *web IDE* HTTP endpoints directly —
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

JUnit 5 unit tests cover the source parsing: `HubitatSource`, `AppTypeDetector`, `HubitatInputs` and `GroovyText`, which are
pure text functions with no IntelliJ classes (keep them that way, or they can't be unit tested). Code completion is
covered by `HubitatCompletionTest`, an IntelliJ platform test (`BasePlatformTestCase`, JUnit 3 style, run through
the vintage engine) that loads the plugin and the Groovy plugin in a headless IDE and checks what resolves. Network calls, the
dialog and settings are untested; check those against a real hub with `runIde`. Sample files with the known traps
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

No tool window, no services beyond persisted settings. `plugin.xml` registers:
- Code completion, in `hubitat-groovy.xml`: loaded only when the Groovy plugin is (`<depends optional="true">`), so
  install still works in IDEs without it. See *Code completion* below.
- `HubitatAction` ("Install to Hubitat", added to `MainToolbarRight`) — always opens the dialog.
- `HubitatQuickAction` ("Quick Install to Hubitat", in no group, no default shortcut — meant to be bound in
  *Keymap*) — same class with `quickInstall = true`: skips the dialog when hub IP + type are already known.
- `HubitatSettingsState` (application service) and `HubitatConfigurable` (*Settings → Tools → Hubitat*: the saved
  hub list, the code completion on/off switch).
- A `Hubitat` notification group, used for quick install results.

`HubitatAction.actionPerformed` is the whole flow:

1. **Detect** — reads the selected editor's `Document` text. `HubitatSource.parseDefinition()` locates `definition` + `(` and
   returns the balanced paren contents; no definition block means it's not a Hubitat file. It works on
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
   - `parseValue(scope, key)` does the actual match via a cached regex, `(?<![A-Za-z0-9_])key\s*:` plus a quoted or
     bare value. The lookbehind is what stops `name` matching `fileName:`; single and double quotes both work.
2. **Classify app vs. driver** — `detectType()`, first hit wins, logic in `AppTypeDetector` (pure text, no IntelliJ
   classes): `type:` comment (`app` / `device` / `driver`) → the path→isApp map cached in settings (the user's last
   pick; it sits *above* the code heuristics so a wrong guess can be corrected once in the dialog and stays
   corrected) → `fromSource()` heuristics on the code with comments and string contents stripped (`metadata {` /
   `capability "…"` ⇒ driver; `page(` / `dynamicPage(` / `section(` / `mappings {` ⇒ app; then app-only
   `definition` keys like `iconUrl:` / `parent:`) → `fromPath()`: whole words in the file name, then its folder
   (`app`, `driver`, `device`, `drivers/`…; last word wins, so "device-manager-app" is an app) → the dialog.
   Ordering matters: drivers also use `section(` in preferences and copy-paste app keys like `category:` /
   `iconUrl:` into their definitions, so the driver check runs first. Patterns must stay anchored: a bare `page`
   substring matches the namespace `jpage4500`. A path guess sets `isAppGuessed`, which makes quick install open the
   dialog anyway.
3. **Prompt** — `HubitatInstallDialog` (hand-built Swing `GridBagLayout`, not a `.form`) collects IP (editable
   dropdown of saved hubs) + type and doubles as the progress/results log via `addResult()`. It does *not* close on OK: `doOKAction` delegates to an
   `InstallListener`; returning `true` disables the OK button and the background work streams status into the results
   area until `done()` flips the button to "Close".
   *Quick install* skips this step when it can: `installInBackground()` runs the same upload as a
   `Task.Backgroundable` (status bar progress) with `QuickInstallProgress` reporting the result as a notification; a
   failure's notification offers to open the dialog pre-filled with the log.
4. **Upload** — `install(InstallProgress, details)`; both the dialog and `QuickInstallProgress` implement
   `InstallProgress` (`addResult`/`done`/`failed`). The dialog path spawns a raw `new Thread(...)` because HTTP on
   the EDT would freeze the IDE. `appId` is reset on every attempt — an ID looked up on one hub is wrong on another. Everything after the
   dialog callback runs off-EDT, so `addResult`/`done`/`failed` hop back via `invokeLater` with
   `ModalityState.any()` — plain `invokeLater` would not run while the modal dialog is up. Anything else touching
   Swing from that thread must do the same (see `showWarning`).

### Hub endpoints (all plain `http://<hubIp>`, no auth beyond a session cookie)

| Purpose | Request |
| --- | --- |
| List existing drivers / apps | `GET /hub2/userDeviceTypes`, `GET /hub2/userAppTypes` → `List<UserDeviceType>` |
| Update existing | `POST /device/ideUpdate?id=N` or `/app/ideUpdate?id=N`, body = raw source, `text/plain; charset=ISO-8859-1` |
| Install new | `GET /driver/create` (to obtain `HUBSESSION` cookie + valid Referer), then `POST /driver/saveOrUpdateJson` or `/app/saveOrUpdateJson` with JSON `InstallRequest{source, version}` |

Note the endpoint asymmetry: update uses `/device/…` while create uses `/driver/…`. Both return
`InstallResult{success, message}`. Sample captured request/response pairs are in `docs/doc_install.txt` and
`docs/doc_update.txt` — the canonical reference when an endpoint's shape is in question.

If no `id:` is in the source, `lookupAppId()` fetches the list and matches on exact `name` + `namespace`; a miss falls
through to `installApp()` rather than erroring, which is what makes "just hit Install on a brand-new file" work.

### Code completion

Hubitat's API (`log`, `sendEvent()`, `input()`, `hubitat.device.HubAction`…) comes from stubs: `.java` files in
`src/stubs/java`, compiled by the `stubs` source set only to catch mistakes, and copied as **source** into the plugin
jar under `/hubitat-stubs` (outside any package path, so the plugin's class loader never sees them). Nothing is
written to the user's project, and nothing runs: no GDSL. The `com.jpage4500.hubitat.stubs` classes (`CommonApi`,
`DriverApi`, `AppApi`) aren't real Hubitat classes; their fields and methods are what a script can use without an
import. Fields become properties (`log.debug`); closures are typed `Object` so the stubs don't need Groovy.

It can be turned off (*Settings → Tools → Hubitat → Enable code completion*, `HubitatSettingsState.codeCompletion`)
for people with their own GDSL/stubs. Everything is gated in two places: `HubitatFileKind.of()` returns NONE and
`HubitatStubs.getRoot()` returns null (`getBundledRoot()` ignores the setting). `CodeCompletionRefresh` applies a
change to open projects without a restart (library roots event, `dropPsiCaches`, re-highlight); per-file caches
depend on `CODE_COMPLETION_TRACKER`. The settings classes only use platform APIs, so they load without Groovy.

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

### Supporting pieces

- `NetworkHelper` — `HttpURLConnection` wrapper with its own flat cookie store (`HUBSESSION` must survive the
  `create` → `saveOrUpdateJson` pair), gzip/deflate decoding, 5s timeouts, redirects disabled (a 302 with no body is
  a normal outcome). Never throws: errors come back as `HttpResponse{status:-1, body:message}`, and `body` is null
  when there was no content — check before printing it. The cookie store has no notion of host, so a fresh instance
  is created per install (`DriverDetails.networkHelper`); reusing one across hubs would replay the wrong session.
  Note `getHeaders()` sets `Host: <ip>:8080`, which `HttpURLConnection` silently drops as a restricted header.
- `HubitatSettingsState` — `PersistentStateComponent` in `HubitatPlugin.xml`; stores the last hub IP, the saved hub
  list, and a `filePath → isApp` map so a file's type is remembered. `hubList()` folds the last-used IP into the
  list (settings from before the list existed only had that); it is deliberately not named `getHubs()`, which
  `XmlSerializer` would treat as a bean property.
- `GsonHelper` — lazily built singleton `Gson` with `LOWER_CASE_WITH_UNDERSCORES` naming and an
  `@ExcludeFromSerialization` exclusion strategy (used to keep the whole file body out of debug log lines).
- `TextUtils` — null-safe string helpers; prefer these over raw `String` methods to match surrounding code.

## Conventions

- New user-visible progress goes through `InstallProgress.addResult(...)` (never the dialog directly — quick install has none), using the existing 🔹/✅/❌ prefixes.
- Keep all network calls off the EDT.
- No `null`-returning surprises: helpers return empty collections / sentinel values instead.
