/**
 * Android TV driver
 *
 * hubitat start
 * hub: 192.168.0.200
 * type: device
 * id: 1782
 * hubitat end
 */
import groovy.transform.Field

// map of package -> app info; its "name:" keys used to be picked up as the driver name
@Field static final Map APPS = [
    "com.netflix.ninja": [name: "Netflix", id: 5],
    "com.google.android.youtube.tv": [name: "YouTube", id: 6],
]

metadata {
    definition(name: "Android TV Plus", namespace: "jpage4500", author: "Joe Page",
            importUrl: "https://raw.githubusercontent.com/jpage4500/hubitat-drivers/master/android-tv-plus.groovy") {
        capability "Switch"
        capability "Refresh"
        attribute "app", "string"
        command "launchApp", [[name: "app", type: "STRING"]]
    }
    preferences {
        // drivers can use section(..) too - must not make this an app
        section("Settings") {
            input name: "debugLog", type: "bool", title: "Debug logging", defaultValue: false
        }
    }
}

def on() {
    log.debug "on: ${APPS.size()} apps"
}
