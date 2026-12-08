package com.jpage4500.hubitat;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class HubitatInputsTest {

    /** "name:type:multiple" for each input, comma separated */
    private static String inputs(String text) {
        return HubitatInputs.parse(text).stream()
                .map(i -> i.name() + ":" + i.type() + (i.multiple() ? ":multiple" : ""))
                .collect(Collectors.joining(", "));
    }

    @Test
    void namedArguments() {
        assertEquals("debugLog:bool", inputs("input name: \"debugLog\", type: \"bool\", title: \"Debug\""));
        assertEquals("debugLog:bool", inputs("input type: 'bool', name: 'debugLog'"));
    }

    @Test
    void positionalArguments() {
        assertEquals("switches:capability.switch:multiple",
                inputs("input \"switches\", \"capability.switch\", title: \"Switches\", multiple: true"));
        assertEquals("level:number", inputs("input('level', 'number')"));
    }

    @Test
    void parensAcrossLines() {
        assertEquals("level:number", inputs("input(name: \"level\",\n      type: \"number\",\n      range: \"1..100\")"));
    }

    @Test
    void parenlessAcrossLines() {
        assertEquals("level:number, other:text", inputs("""
                input name: "level",
                      type: "number"
                input "other", "text"
                """));
    }

    @Test
    void insidePreferences() {
        String text = Samples.load("driver-netflix-map.groovy");
        assertEquals("debugLog:bool", inputs(text));
    }

    @Test
    void noType() {
        assertEquals("x:null", inputs("input \"x\""));
    }

    @Test
    void runtimeNamesSkipped() {
        assertEquals("", inputs("input \"sw${i}\", \"bool\""));
        assertEquals("", inputs("input name: \"sw${i}\", type: \"bool\""));
        assertEquals("", inputs("input name: someName, type: \"bool\""));
        assertEquals("", inputs("input someName, \"bool\""));
    }

    @Test
    void displayOnlyTypesSkipped() {
        assertEquals("", inputs("input name: \"refresh\", type: \"button\", title: \"Refresh\""));
    }

    @Test
    void notCalls() {
        assertEquals("", inputs("def input = 5\ninput.size()\nsettings.input\nmyinput \"x\", \"bool\""));
    }

    @Test
    void commentsAndStringsIgnored() {
        assertEquals("", inputs("// input \"old\", \"bool\"\n/* input name: \"older\" */"));
        assertEquals("", inputs("log.debug \"input name: 'x', type: 'bool'\""));
        // a key inside a string value isn't an argument
        assertEquals("real:text", inputs("input title: \"name: fake\", name: \"real\", type: \"text\""));
    }

    @Test
    void firstDeclarationWins() {
        assertEquals("x:bool", inputs("input \"x\", \"bool\"\ninput \"x\", \"text\""));
    }

    @Test
    void nameOffsetPointsAtTheName() {
        String text = "  input name: \"debugLog\", type: \"bool\"";
        int offset = HubitatInputs.parse(text).get(0).nameOffset();
        assertTrue(text.startsWith("debugLog", offset));
    }

    @Test
    void javaTypes() {
        List<HubitatInputs.Input> list = HubitatInputs.parse("""
                input "a", "bool"
                input "b", "number"
                input "c", "decimal"
                input "d", "enum", options: ["x", "y"]
                input "e", "enum", multiple: true
                input "f", "capability.switch"
                input "g", "capability.switch", multiple: true
                input "h", "device.MyDriver"
                input "i", "text"
                input "j"
                """);
        assertEquals(List.of("java.lang.Boolean", "java.lang.Number", "java.math.BigDecimal", "java.lang.String",
                        "java.util.List<java.lang.String>", "com.hubitat.app.DeviceWrapper",
                        "java.util.List<com.hubitat.app.DeviceWrapper>", "com.hubitat.app.DeviceWrapper",
                        "java.lang.String", "java.lang.Object"),
                list.stream().map(HubitatInputs.Input::javaType).toList());
    }
}
