package com.jpage4500.hubitat;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class HubitatSourceTest {

    /** name | namespace from the definition(..) block, the same way HubitatAction reads them */
    private static String nameAndNamespace(String text) {
        String definition = HubitatSource.parseDefinition(text);
        if (definition == null) return null;
        return HubitatSource.parseValue(definition, "name") + " | " + HubitatSource.parseValue(definition, "namespace");
    }

    @Nested
    class ParseDefinition {
        @Test
        void app() {
            assertEquals("Hub | jp", nameAndNamespace("definition(name: \"Hub\", namespace: \"jp\")\npreferences {}"));
        }

        @Test
        void driverInsideMetadata() {
            assertEquals("Dev | jp", nameAndNamespace(
                    "metadata {\n  definition (name: 'Dev', namespace: 'jp') {\n    capability \"Switch\"\n  }\n}"));
        }

        @Test
        void missingDefinitionIsNotAHubitatFile() {
            assertNull(HubitatSource.parseDefinition("def foo() { return [name: 'x'] }"));
            assertNull(HubitatSource.parseDefinition(""));
            assertNull(HubitatSource.parseDefinition(null));
        }

        @Test
        void unclosedDefinitionIsNotAHubitatFile() {
            assertNull(HubitatSource.parseDefinition("definition(name: \"x\", namespace: \"y\""));
        }

        @Test
        void skipsLineCommentedDefinition() {
            assertEquals("New | jp", nameAndNamespace(
                    "// definition(name: \"Old\", namespace: \"x\")\ndefinition(name: \"New\", namespace: \"jp\")"));
        }

        @Test
        void skipsBlockCommentedDefinition() {
            assertEquals("Real | jp", nameAndNamespace(
                    "/* sample:\n metadata { definition(name: \"Sample\", namespace: \"x\") }\n*/\n"
                            + "metadata {\n definition(name: \"Real\", namespace: \"jp\") { capability \"Switch\" }\n}"));
        }

        @Test
        void ignoresCommentedOutNameInsideDefinition() {
            assertEquals("New Name | jp", nameAndNamespace(
                    "definition(\n  // name: \"Old Name\",\n  name: \"New Name\",\n  namespace: \"jp\")"));
        }

        @Test
        void ignoresTrailingCommentsInsideDefinition() {
            assertEquals("C | jp", nameAndNamespace("definition(name: \"C\", // the name (shown in the hub)\n namespace: \"jp\") // done"));
        }

        @Test
        void skipsDefinitionInsideString() {
            assertEquals("Real | jp", nameAndNamespace(
                    "log.debug \"definition(name: bogus)\"\ndefinition(name: \"Real\", namespace: \"jp\")"));
        }

        @Test
        void skipsDefinitionWithoutName() {
            // eg. a helper method that happens to be called definition()
            assertEquals("Real | jp", nameAndNamespace(
                    "def x = definition(\"namespace\")\ndefinition(name: \"Real\", namespace: \"jp\")"));
        }

        @Test
        void parensAndUrlsInValues() {
            assertEquals("A (beta) | jp", nameAndNamespace(
                    "definition(name: \"A (beta)\", namespace: \"jp\", importUrl: \"https://x.com/a.groovy\")"));
            assertEquals("B | jp", nameAndNamespace("definition(importUrl: \"https://x.com/a\", name: 'B', namespace: 'jp')"));
        }

        @Test
        void unterminatedQuoteEarlierInFile() {
            assertEquals("D | jp", nameAndNamespace("def s = \"oops\ndefinition(name: \"D\", namespace: \"jp\")"));
        }

        @Test
        void ignoresNameKeysOutsideDefinition() {
            // the bug that installed a duplicate driver: [name: "Netflix"] in a @Field map above metadata
            assertEquals("Android TV Plus | jpage4500", nameAndNamespace(Samples.load("driver-netflix-map.groovy")));
        }

        @Test
        void misleadingCommentsInApp() {
            assertEquals("Switch Mirror | jpage4500", nameAndNamespace(Samples.load("app-misleading-comments.groovy")));
        }

        @Test
        void multiLineDefinition() {
            assertEquals("Air Purifier | someone", nameAndNamespace(Samples.load("driver-copied-app-keys.groovy")));
        }
    }

    @Nested
    class ParseValue {
        @Test
        void quotedAndUnquotedValues() {
            assertEquals("File Manager Device", HubitatSource.parseValue("name: \"File Manager Device\",", "name"));
            assertEquals("go2rtc", HubitatSource.parseValue("name: 'go2rtc', namespace: 'x'", "name"));
            assertEquals("1782", HubitatSource.parseValue("// id: 1782 ", "id"));
            assertEquals("192.168.0.200", HubitatSource.parseValue(" * hub:192.168.0.200", "hub"));
        }

        @Test
        void wholeKeyOnly() {
            // the lookbehind stops "name" matching fileName: / displayName:
            assertEquals("real", HubitatSource.parseValue("fileName: \"x\", displayName: \"y\", name: \"real\"", "name"));
            assertNull(HubitatSource.parseValue("fileName: \"x\"", "name"));
            assertEquals("real", HubitatSource.parseValue("filename: \"x\", username: 'y', name: \"real\"", "name"));
            assertNull(HubitatSource.parseValue("app_id: 5, deviceid: 6", "id"));
        }

        @Test
        void keyMatchIsCaseSensitive() {
            assertNull(HubitatSource.parseValue("Name: \"x\"", "name"));
        }

        @Test
        void skipsEmptyValues() {
            assertEquals("second", HubitatSource.parseValue("name: \"\", name: \"second\"", "name"));
            assertNull(HubitatSource.parseValue("name: \"  \"", "name"));
        }

        @Test
        void unquotedValueStopsAtCommaOrParen() {
            assertEquals("5", HubitatSource.parseValue("id: 5, other: 6)", "id"));
            assertEquals("5", HubitatSource.parseValue("(id: 5)", "id"));
        }

        @Test
        void rejectsOverlongValue() {
            assertNull(HubitatSource.parseValue("name: \"" + "x".repeat(257) + "\"", "name"));
            assertEquals(256, HubitatSource.parseValue("name: \"" + "x".repeat(256) + "\"", "name").length());
        }

        @Test
        void missingKey() {
            assertNull(HubitatSource.parseValue("namespace: \"x\"", "name"));
            assertNull(HubitatSource.parseValue("", "name"));
            assertNull(HubitatSource.parseValue(null, "name"));
        }
    }

    @Nested
    class ParseComment {
        @Test
        void hubitatBlock() {
            String text = Samples.load("driver-netflix-map.groovy");
            assertEquals("192.168.0.200", HubitatSource.parseComment(text, "hub"));
            assertEquals("device", HubitatSource.parseComment(text, "type"));
            // [name: "Netflix", id: 5] in code must not win
            assertEquals("1782", HubitatSource.parseComment(text, "id"));
        }

        @Test
        void blockWinsOverOtherComments() {
            String text = "// id: 1\n// hubitat start\n// id: 2\n// hubitat end\n// id: 3";
            assertEquals("2", HubitatSource.parseComment(text, "id"));
        }

        @Test
        void onlyBlockIsSearchedWhenPresent() {
            assertNull(HubitatSource.parseComment("// hub: 10.0.0.1\n// hubitat start\n// type: app\n// hubitat end", "hub"));
        }

        @Test
        void blockWithoutEnd() {
            assertEquals("app", HubitatSource.parseComment("// hubitat start\n// type: app\n", "type"));
        }

        @Test
        void anyCommentLineWithoutBlock() {
            assertEquals("10.0.0.1", HubitatSource.parseComment("// hub: 10.0.0.1", "hub"));
            assertEquals("10.0.0.1", HubitatSource.parseComment("/**\n * hub: 10.0.0.1\n */", "hub"));
            assertEquals("10.0.0.1", HubitatSource.parseComment("  /* hub: 10.0.0.1 */", "hub"));
            assertEquals("1782", HubitatSource.parseComment("/* id: 1782*/", "id"));
            assertEquals("10.0.0.1", HubitatSource.parseComment("/* hub: \"10.0.0.1\" */", "hub"));
        }

        @Test
        void wholeKeyOnly() {
            // "github:" contains "hub:"
            assertNull(HubitatSource.parseComment("/**\n * github: jpage4500\n */", "hub"));
            assertEquals("10.0.0.1", HubitatSource.parseComment("// github: jpage4500\n// hub: 10.0.0.1", "hub"));
        }

        @Test
        void ignoresKeyInsideSentence() {
            // was used as the hub address: "[bytes"
            String text = "// free space as last reported by the hub: [bytes, at]";
            assertNull(HubitatSource.parseComment(text, "hub"));
            assertEquals("10.0.0.1", HubitatSource.parseComment(text + "\n// hub: 10.0.0.1", "hub"));
            // would have updated the wrong app/driver
            assertNull(HubitatSource.parseComment("/*\n * look up the device by id: 5\n */", "id"));
            assertNull(HubitatSource.parseComment("// POST /verification {type: 8, email}", "type"));
        }

        @Test
        void ignoresCode() {
            assertNull(HubitatSource.parseComment("def m = [id: 5]\nsendEvent(name: 'x', id: 6)", "id"));
            assertEquals("7", HubitatSource.parseComment("def m = [id: 5]\n// id: 7", "id"));
        }
    }

    @Nested
    class ParseHeader {
        @Test
        void library() {
            HubitatSource.Header header = HubitatSource.parseHeader(
                    "library(name: \"Utils\", namespace: \"jp\", author: \"me\", description: \"x\")\n\ndef helper() {}");
            assertNotNull(header);
            assertTrue(header.library());
            assertEquals("Utils", HubitatSource.parseValue(header.block(), "name"));
            assertEquals("jp", HubitatSource.parseValue(header.block(), "namespace"));
        }

        @Test
        void definitionWinsOverLibraryMention() {
            // an app that includes a library and calls something named library(..)
            HubitatSource.Header header = HubitatSource.parseHeader(
                    "#include jp.Utils\ndefinition(name: \"App\", namespace: \"jp\")\ndef x() { library(name: 'y') }");
            assertNotNull(header);
            assertFalse(header.library());
            assertEquals("App", HubitatSource.parseValue(header.block(), "name"));
        }

        @Test
        void commentedOutOrQualifiedLibraryIsNotOne() {
            assertNull(HubitatSource.parseHeader("// library(name: \"x\", namespace: \"y\")\ndef a() {}"));
            assertNull(HubitatSource.parseHeader("def a() { foo.library(name: \"x\") }"));
            assertNull(HubitatSource.parseHeader("def a() {}"));
        }
    }
}
