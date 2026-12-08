/**
 * Switch Mirror
 *
 * Mirrors any device with capability "Switch" onto another.
 * This is an app, not a driver: there is no metadata { } block.
 *
 * Old header, kept for reference:
 * definition(name: "Switch Mirror (old)", namespace: "legacy")
 */

/*
definition(
    name: "Sample App",
    namespace: "example")
*/

definition(
    // name: "Switch Mirror v1",
    name: "Switch Mirror",
    namespace: "jpage4500",
    author: "Joe Page",
    description: "Keeps switches in sync (see https://example.com/docs)",
    category: "Convenience",
    iconUrl: "",
    iconX2Url: "")

preferences {
    page(name: "mainPage")
}

def mainPage() {
    dynamicPage(name: "mainPage", title: "Switch Mirror", install: true, uninstall: true) {
        section {
            input "source", "capability.switch", title: "Source"
            paragraph "capability 'Switch' devices only"
        }
    }
}
