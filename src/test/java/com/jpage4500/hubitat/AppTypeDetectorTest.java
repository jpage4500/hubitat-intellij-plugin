package com.jpage4500.hubitat;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AppTypeDetectorTest {

    /** detect from a whole file, the same way HubitatAction does */
    private static Boolean fromSource(String text) {
        return AppTypeDetector.fromSource(text, HubitatSource.parseDefinition(text));
    }

    /** "app" / "driver" / "unknown" - easier to read in CsvSource tables than true/false/null */
    private static String typeName(Boolean isApp) {
        return isApp == null ? "unknown" : isApp ? "app" : "driver";
    }

    @Nested
    class FromTypeComment {
        @ParameterizedTest
        @CsvSource({
                "app, app",
                "App, app",
                "application, app",
                "device, driver",
                "DEVICE, driver",
                "driver, driver",
                "device driver, driver",
                "zigbee, unknown",
                "'', unknown",
        })
        void values(String type, String expected) {
            assertEquals(expected, typeName(AppTypeDetector.fromTypeComment(type)));
        }

        @Test
        void missing() {
            assertNull(AppTypeDetector.fromTypeComment(null));
        }
    }

    @Nested
    class FromSource {
        @Test
        void driverWithSectionInPreferences() {
            // section(..) also appears in drivers: the driver check has to run first
            assertFalse(fromSource(Samples.load("driver-netflix-map.groovy")));
        }

        @Test
        void driverWithCopiedAppKeys() {
            // category / iconUrl copied from an app template into a driver's definition
            assertFalse(fromSource(Samples.load("driver-copied-app-keys.groovy")));
        }

        @Test
        void appWithDriverWordsInComments() {
            // header comment mentions capability "Switch" and metadata { }; a string mentions capability 'Switch'
            assertTrue(fromSource(Samples.load("app-misleading-comments.groovy")));
        }

        @Test
        void appWithoutPages() {
            assertTrue(fromSource(Samples.load("app-no-pages.groovy")));
        }

        @Test
        void unknown() {
            assertNull(fromSource(Samples.load("unknown-type.groovy")));
        }

        static Stream<Arguments> codeSamples() {
            return Stream.of(
                    Arguments.of("metadata { definition(name: 'x') {} }", "driver"),
                    Arguments.of("metadata{\n}", "driver"),
                    Arguments.of("capability \"Switch\"", "driver"),
                    Arguments.of("capability 'Switch'", "driver"),
                    Arguments.of("preferences { page(name: 'main') }", "app"),
                    Arguments.of("dynamicPage(name: 'p') {}", "app"),
                    Arguments.of("section('Settings') {}", "app"),
                    Arguments.of("section(\"Settings\") {}", "app"),
                    Arguments.of("section {}", "app"),
                    Arguments.of("section\n{}", "app"),
                    Arguments.of("mappings { }", "app"),
                    // "//" inside a string is not a comment
                    Arguments.of("def s = \"http://x\"; metadata {\n}", "driver"),
                    // keywords inside a triple-quoted string
                    Arguments.of("def s = \"\"\"\nmetadata { \"q\" \n\"\"\"\ndynamicPage(name:'p')", "app"),
                    // a stray quote only blanks to the end of its line
                    Arguments.of("def s = \"oops\ndef t = 'it''s'\nmetadata {\n}", "driver"),
                    Arguments.of("def s = \"a \\\" capability 'x' \"\npage(name:'p')", "app"),
                    Arguments.of("// capability 'Switch'\nsection('a'){}", "app"),
                    Arguments.of("/* metadata { } */\nsection('a'){}", "app"),
                    Arguments.of("paragraph \"needs capability 'Switch'\"\nsection('a'){}", "app")
            );
        }

        @ParameterizedTest
        @MethodSource("codeSamples")
        void code(String code, String expected) {
            assertEquals(expected, typeName(AppTypeDetector.fromSource(code, "")), code);
        }

        @Test
        void anchoredKeywords() {
            // keywords at the end of longer names, "page" inside the jpage4500 namespace, "capability." in an input type
            assertNull(AppTypeDetector.fromSource(
                    "def jpage4500(x) {}\ndef homepage() {}\ndef subsection('a') {}\ndef mymetadata {}\n"
                            + "def mymappings {}\ninput 'sw', 'capability.switch'\ndef nocapability 'x'", ""));
        }

        @Test
        void appOnlyDefinitionKeys() {
            assertTrue(AppTypeDetector.fromSource("", "name: 'x', parent: 'jp:Parent'"));
            assertTrue(AppTypeDetector.fromSource("", "name: 'x', singleInstance: true"));
            assertTrue(AppTypeDetector.fromSource("", "name: 'x', iconUrl: ''"));
            // a key name inside a value doesn't count
            assertNull(AppTypeDetector.fromSource("", "name: 'x', description: 'parent: no'"));
            // nor does a longer key that ends in one
            assertNull(AppTypeDetector.fromSource("", "name: 'x', myparent: 'y'"));
        }
    }

    @Nested
    class FromPath {
        @ParameterizedTest
        @CsvSource({
                "/a/b/go2rtc-app.groovy, app",
                "/a/b/life360_app.groovy, app",
                "/a/b/MyHubApp.groovy, app",
                "/a/b/GameTime Parent App.groovy, app",
                "/a/b/device-manager-app.groovy, app",
                "/a/b/go2rtc-driver.groovy, driver",
                "/a/b/file-manager-device.groovy, driver",
                "/a/b/appliance-driver.groovy, driver",
                "/a/b/apple-tv.groovy, unknown",
                "/a/b/appliance.groovy, unknown",
                "/a/b/happy.groovy, unknown",
                "/a/apps/foo.groovy, app",
                "/a/Drivers/foo.groovy, driver",
                "/a/hubitat-drivers/test/foo.groovy, unknown",
                "/a/apps/foo-driver.groovy, driver",
                "C:\\code\\Drivers\\foo.groovy, driver",
                "foo.groovy, unknown",
                "'', unknown",
        })
        void paths(String path, String expected) {
            assertEquals(expected, typeName(AppTypeDetector.fromPath(path)), path);
        }

        @Test
        void missing() {
            assertNull(AppTypeDetector.fromPath(null));
        }
    }
}
