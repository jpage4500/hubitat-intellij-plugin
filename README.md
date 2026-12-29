# hubitat-intellij-plugin
<img src="logo.png" width="100"/>

[![JetBrains Marketplace](https://img.shields.io/jetbrains/plugin/v/36340?label=JetBrains%20Marketplace)](https://plugins.jetbrains.com/plugin/36340-install-to-hubitat-hub)
[![Downloads](https://img.shields.io/jetbrains/plugin/d/36340)](https://plugins.jetbrains.com/plugin/36340-install-to-hubitat-hub)

## An IntelliJ plugin for Hubitat app/driver developers

## Features
- Update existing app, driver or library on Hubitat Hub
- Install new app, driver or library to Hubitat Hub
- Quick Install: bind a keyboard shortcut and upload in the background, no dialog
- Hubs with Hub Login Security or HTTPS
- Code completion, navigation and quick docs for the Hubitat API (`log`, `sendEvent`, `runIn`, `device`, `subscribe`…)
- Works out whether a file is an app or a driver, and remembers your hubs
- No changes to code required!

## Screenshots
<img src="docs/screenshot_driver_update.png" height="300"/>
<img src="docs/screenshot_settings.png" height="300"/>

## Install
Works in IntelliJ IDEA and other JetBrains IDEs (2023.3 or newer).

- In the IDE, open **Settings → Plugins → Marketplace**, search for **Hubitat**, and install **Install to Hubitat Hub**
  - or install it from the [JetBrains Marketplace page](https://plugins.jetbrains.com/plugin/36340-install-to-hubitat-hub)
- Updates are offered automatically through the IDE
- An icon should show up in the toolbar automatically after install
- IF not, add the action to your toolbar (see below)

<details>
  <summary>Install manually from disk</summary>

- Download the latest `.zip` from Github [Releases](https://github.com/jpage4500/hubitat-intellij-plugin/releases)
- In the IDE: **Settings → Plugins → ⚙️ → Install Plugin from Disk…** and pick the zip
  (see [JetBrains docs](https://www.jetbrains.com/help/idea/managing-plugins.html#install_plugin_from_disk))

</details>

<details>
  <summary>Add action to toolbar</summary>

- ![toolbar_icon](docs/toolbar_icon.png)
- If not, right-click on the toolbar -> Customize
- ![toolbar_customize](docs/toolbar_customize.png)
- Click Add
- ![toolbar_add](docs/toolbar_add.png)
- Search for Hubitat and click Add
- ![toolbar_install](docs/toolbar_install.png)

</details> 
 
## Usage
- Click the icon in the toolbar and hit Install

The plugin will **first** check if you have the following comments defined in your code:
```
// hubitat start
// hub: 192.168.0.200
// type: device
// id: 1782
// hubitat end
```
`type` can be `app`, `device` or `driver`. A one-line `/* id: 1782 */` comment works too. `hub` can include a port
(`192.168.0.200:8080`) or be a host name.

However, none of this is required. The plugin is designed to work without adding anything to your code.

When you run the plugin, you'll be prompted to enter the Hubitat IP and select app or device driver

- The Hubitat IP will be saved so you don't have to enter it again.
- The plugin detects whether the file is an app or a device driver from the code (`metadata {`, `capability`, `page(`,
  `dynamicPage(`, `mappings {`…), then from the file or folder name (`apps/`, `drivers/`, `my-device`…).
- The plugin will also remember which type you picked (app or device driver) for a given file for next time. If it
  guessed wrong, correct it once in the dialog and it sticks.
- If you don't have "id: 1234" defined in the code, the plugin will **lookup the ID** for you.
- If the app or driver doesn't exist, the plugin will **install** a new app/driver for you.
- Libraries (a file with a `library(name: …, namespace: …)` block) are installed and updated the same way.
- Hubs you've used are offered in a dropdown; manage the list in **Settings → Tools → Hubitat**.

### Hub Login Security and HTTPS
If your hub has **Hub Login Security** turned on, or you want to connect over HTTPS, edit the hub in
**Settings → Tools → Hubitat** (or use the *HTTPS / login…* link in the install dialog):

- **Use HTTPS**: connects to `https://<hub>:8443` (add a port to the address to use another one). *Accept the hub's
  self-signed certificate* is on by default, since a hub's certificate is self-signed.
- **Hub Login Security**: the user name and password are used to log in before each upload. The password is kept in
  the IDE's password safe (the system keychain), not in the settings file.

If the hub answers with a redirect to its login page, the install log says so and points to these settings.

### Quick install (keyboard shortcut)
The toolbar icon always opens the install dialog. For a one-keystroke upload, bind a shortcut to
**Quick Install to Hubitat** in **Settings → Keymap**. When the hub IP and app/driver type are already known (from the
header comments or from the last time you installed that file), it uploads in the background and shows the result
as a notification. Otherwise, or if the install fails, it opens the dialog.

## Code completion
In a Hubitat app or driver (any Groovy file with a `definition(...)` block), the Hubitat API resolves like ordinary code:

- Built-ins complete and aren't underlined: `log`, `settings`, `state`, `location`, `sendEvent`, `runIn`, `schedule`,
  `httpGet`, `asynchttpGet`…
- Apps and drivers get their own API: a driver gets `device`, `capability`, `attribute`, `command`; an app gets `app`,
  `subscribe`, `dynamicPage`, `section`, `atomicState`
- Input names work as variables: after `input name: "debugLog", type: "bool"`, `debugLog` resolves, and Cmd/Ctrl+click
  goes to the input. `capability.*` inputs are typed as devices (a list with `multiple: true`)
- Hubitat classes like `hubitat.device.HubAction` resolve; typing `HubAct` offers the class and adds the import
- Z-Wave: `zwave.` offers the command classes and `zwave.batteryV1.` their commands; a command's fields are its named
  arguments (`zwave.basicV1.basicSet(value: 0xFF)`), and the command classes in `zwaveEvent()` resolve with their
  fields (`def zwaveEvent(hubitat.zwave.commands.batteryv1.BatteryReport cmd)` → `cmd.batteryLevel`)
- Zigbee (`zigbee.readAttribute`, `zigbee.parseDescriptionAsMap`…), `interfaces` (`webSocket`, `mqtt`, `rawSocket`,
  `eventStream`), `HubMultiAction`, `HexUtils` and `ColorUtils`
- Quick docs (Ctrl+Q / F1) and Cmd/Ctrl+click on a built-in show a short description
- Options maps complete their keys: `input name: "x", type: "bool", ` offers `title`, `defaultValue`, `required`…;
  same for `sendEvent`, `httpGet`, `page`, `href` and both kinds of `definition`
- Methods the hub calls by name aren't reported as unused: `installed`, `updated`, `parse`, the commands of the
  driver's capabilities (`capability "Switch"` → `on`, `off`) and `command "name"`s, and handlers named in a string
  (`runIn(1800, "logsOff")`, `subscribe(sw, "switch", "switchHandler")`, `page(name: "mainPage")`)
- Libraries get both the app and the driver API

### API docs from your hub
Hub platform 2.5.2 and newer serve their own API documentation. When it's available, Quick Documentation shows it
instead of the short built-in descriptions: every overload with its full description, and a link to the hub's API
documentation page. The docs come from your default hub (the one used last), download in the background, and are
kept so they still work while the hub is offline. Turn this off in **Settings → Tools → Hubitat**.

Other Groovy files are left alone, and nothing is added to your project. The API definitions are only loaded once you
open a Hubitat app or driver, so other projects aren't slowed down. It needs the Groovy plugin (bundled with
IntelliJ IDEA); install and upload work without it. If you use your own GDSL or stubs, turn it off in
**Settings → Tools → Hubitat → Enable code completion**.

The API definitions are plain Java stubs in [`src/stubs/java`](src/stubs/java). They don't cover everything yet:
pull requests that add or fix them are welcome. The Z-Wave command classes are generated from Hubitat's docs by
[`scripts/zwave-stubs.py`](scripts/zwave-stubs.py); thanks to jtp10181 for the Z-Wave stubs they come from.
