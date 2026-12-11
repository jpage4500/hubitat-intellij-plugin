package com.jpage4500.hubitat;

import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class HubitatCallbacksTest {
    @Test
    void lifecycle() {
        Set<String> app = HubitatCallbacks.methodNames("definition(name: 'a', namespace: 'b')", true);
        assertTrue(app.contains("installed"));
        assertTrue(app.contains("appButtonHandler"));
        assertFalse(app.contains("parse"));

        Set<String> driver = HubitatCallbacks.methodNames("metadata { }", false);
        assertTrue(driver.contains("updated"));
        assertTrue(driver.contains("parse"));
        assertFalse(driver.contains("appButtonHandler"));
    }

    @Test
    void capabilityAndCommandDeclarations() {
        Set<String> names = HubitatCallbacks.methodNames("""
                metadata {
                    definition(name: "x", namespace: "y") {
                        capability "Switch Level"
                        capability 'Refresh'
                        command "launchApp", [[name: "app", type: "STRING"]]
                    }
                }
                """, false);
        assertTrue(names.contains("setLevel"));
        assertTrue(names.contains("refresh"));
        assertTrue(names.contains("launchApp"));
        // Switch isn't declared
        assertFalse(names.contains("on"));
    }

    @Test
    void handlersNamedInStrings() {
        Set<String> names = HubitatCallbacks.methodNames("""
                def updated() {
                    runIn(1800, "logsOff")
                    subscribe(switches, "switch.on", 'switchHandler')
                    log.debug "updated with ${settings.size()} settings"
                }
                // runIn(60, "commentedOut")
                mappings { path("/x") { action: [GET: "listDevices"] } }
                """, true);
        assertTrue(names.contains("logsOff"));
        assertTrue(names.contains("switchHandler"));
        assertTrue(names.contains("listDevices"));
        assertFalse(names.contains("commentedOut"));
        // words in a message aren't method names
        assertFalse(names.contains("settings"));
    }
}
