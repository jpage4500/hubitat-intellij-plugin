# hubitat-intellij-plugin
<img src="logo.png" width="100"/>

[![JetBrains Marketplace](https://img.shields.io/jetbrains/plugin/v/36340?label=JetBrains%20Marketplace)](https://plugins.jetbrains.com/plugin/36340-install-to-hubitat-hub)
[![Downloads](https://img.shields.io/jetbrains/plugin/d/36340)](https://plugins.jetbrains.com/plugin/36340-install-to-hubitat-hub)

## An IntelliJ plugin for Hubitat app/driver developers

## Features
- Update existing app or driver on Hubitat Hub
- Install new app or driver to Hubitat Hub
- Quick Install: bind a keyboard shortcut and upload in the background, no dialog
- Code completion, navigation and quick docs for the Hubitat API (`log`, `sendEvent`, `runIn`, `device`, `subscribe`…)
- Works out whether a file is an app or a driver, and remembers your hubs
- No changes to code required!

## Screenshots
<img src="docs/screenshot_driver_update.png" width="300"/>
<img src="docs/screenshot_install.png" width="300"/>
<img src="docs/screenshot_settings.png" width="300"/>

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
`type` can be `app`, `device` or `driver`. A one-line `/* id: 1782 */` comment works too.

However, none of this is required. The plugin is designed to work without adding anything to your code.

When you run the plugin, you'll be prompted to enter the Hubitat IP and select app or device driver

- The Hubitat IP will be saved so you don't have to enter it again.
- The plugin detects whether the file is an app or a device driver from the code (`metadata {`, `capability`, `page(`,
  `dynamicPage(`, `mappings {`…), then from the file or folder name (`apps/`, `drivers/`, `my-device`…).
- The plugin will also remember which type you picked (app or device driver) for a given file for next time. If it
  guessed wrong, correct it once in the dialog and it sticks.
- If you don't have "id: 1234" defined in the code, the plugin will **lookup the ID** for you.
- If the app or driver doesn't exist, the plugin will **install** a new app/driver for you.
- Hubs you've used are offered in a dropdown; manage the list in **Settings → Tools → Hubitat**.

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
- Quick docs (Ctrl+Q / F1) and Cmd/Ctrl+click on a built-in show a short description

Other Groovy files are left alone, and nothing is added to your project. It needs the Groovy plugin (bundled with
IntelliJ IDEA); install and upload work without it. If you use your own GDSL or stubs, turn it off in
**Settings → Tools → Hubitat → Enable code completion**.

The API definitions are plain Java stubs in [`src/stubs/java`](src/stubs/java). They don't cover everything yet
(Z-Wave and Zigbee classes in particular): pull requests that add or fix them are welcome.
