package com.jpage4500.hubitat.completion;

import com.intellij.codeInsight.completion.CompletionType;
import com.intellij.codeInsight.lookup.Lookup;
import com.intellij.codeInsight.lookup.LookupElement;
import com.intellij.openapi.projectRoots.JavaSdk;
import com.intellij.openapi.vfs.VfsUtil;
import com.intellij.psi.PsiClass;
import com.intellij.psi.PsiDocCommentOwner;
import com.intellij.psi.PsiElement;
import com.intellij.psi.PsiField;
import com.intellij.psi.PsiMember;
import com.intellij.psi.PsiPolyVariantReference;
import com.intellij.psi.PsiReference;
import com.intellij.psi.ResolveResult;
import com.intellij.testFramework.LightProjectDescriptor;
import com.intellij.testFramework.fixtures.BasePlatformTestCase;
import com.intellij.testFramework.fixtures.DefaultLightProjectDescriptor;
import com.jpage4500.hubitat.settings.HubitatSettingsState;

import java.util.List;

/**
 * Code completion against a real (headless) IntelliJ with the Groovy plugin: stubs resolve in Hubitat files, the
 * right API per app/driver, input names as variables, class-name completion with auto-import, nothing in other
 * Groovy files.
 */
public class HubitatCompletionTest extends BasePlatformTestCase {
    /** a real JDK: the default mock JDK isn't in the IDE distribution */
    private static final LightProjectDescriptor DESCRIPTOR = new DefaultLightProjectDescriptor(
            () -> JavaSdk.getInstance().createJdk("jdk", System.getProperty("java.home"), false));

    private static final String DRIVER = """
            import hubitat.device.HubAction
            import hubitat.device.Protocol

            metadata {
                definition(name: "Test Driver", namespace: "test") {
                    capability "Switch"
                    command "launchApp", [[name: "app", type: "STRING"]]
                }
                preferences {
                    input name: "debugLog", type: "bool", title: "Debug logging"
                }
            }

            def on() {
                %s
            }
            """;

    private static final String APP = """
            definition(name: "Test App", namespace: "test", author: "me", description: "x", category: "", iconUrl: "")

            preferences {
                page(name: "mainPage", title: "Main", install: true) {
                    section {
                        input "switches", "capability.switch", title: "Switches", multiple: true
                    }
                }
            }

            def installed() {
                %s
            }
            """;

    @Override
    protected void setUp() throws Exception {
        super.setUp();
        // the test sandbox's VFS cache outlives a build: without a refresh, stubs added since the last run are missing
        VfsUtil.markDirtyAndRefresh(false, true, true, HubitatStubs.getBundledRoot());
    }

    @Override
    protected LightProjectDescriptor getProjectDescriptor() {
        return DESCRIPTOR;
    }

    public void testDriverBuiltins() {
        assertResolvesTo(DRIVER, "send<caret>Event(name: \"switch\", value: \"on\")", "DriverApi");
        assertResolvesTo(DRIVER, "lo<caret>g.debug \"on\"", "CommonApi");
        assertResolvesTo(DRIVER, "log.deb<caret>ug \"on\"", "Log");
        assertResolvesTo(DRIVER, "runI<caret>n(5, \"refresh\")", "CommonApi");
        assertResolvesTo(DRIVER, "device.currentVal<caret>ue(\"switch\")", "DeviceWrapper");
        assertResolvesTo(DRIVER, "def x = settin<caret>gs.debugLog", "CommonApi");
    }

    public void testDriverMetadataDsl() {
        assertResolvesTo(DRIVER.replace("capability \"Switch\"", "capab<caret>ility \"Switch\""), "", "DriverApi");
        assertResolvesTo(DRIVER.replace("input name:", "inp<caret>ut name:"), "", "CommonApi");
    }

    public void testImportsResolve() {
        assertResolvesTo(DRIVER.replace("import hubitat.device.HubAction", "import hubitat.device.Hub<caret>Action"), "",
                "HubAction");
        assertResolvesTo(DRIVER, "sendHubCommand(new HubAction(\"x\", Protocol.L<caret>AN))", "Protocol");
    }

    public void testAppBuiltins() {
        assertResolvesTo(APP, "subscr<caret>ibe(switches, \"switch.on\", \"handler\")", "AppApi");
        assertResolvesTo(APP, "atomicSt<caret>ate.count = 1", "AppApi");
        assertResolvesTo(APP, "unsched<caret>ule()", "CommonApi");
        // app vs driver: a driver-only call doesn't resolve in an app
        assertNull(resolve("app.groovy", APP.formatted("send<caret>Event(name: \"x\", value: 1)")));
    }

    public void testCompletion() {
        myFixture.configureByText("driver.groovy", DRIVER.formatted("sendE<caret>"));
        myFixture.completeBasic();
        List<String> strings = myFixture.getLookupElementStrings();
        // a single match is inserted without showing a list
        if (strings == null) {
            assertTrue(myFixture.getEditor().getDocument().getText().contains("sendEvent"));
        } else {
            assertContainsElements(strings, "sendEvent");
        }

        myFixture.configureByText("driver2.groovy", DRIVER.formatted("subscr<caret>"));
        myFixture.completeBasic();
        List<String> driverStrings = myFixture.getLookupElementStrings();
        if (driverStrings != null) assertDoesntContain(driverStrings, "subscribe");
    }

    public void testJavadoc() {
        PsiElement element = resolve("driver.groovy", DRIVER.formatted("send<caret>Event(name: \"switch\", value: \"on\")"));
        assertInstanceOf(element, PsiDocCommentOwner.class);
        assertNotNull("stub Javadoc", ((PsiDocCommentOwner) element.getNavigationElement()).getDocComment());
    }

    public void testInputVariables() {
        PsiElement debugLog = resolve("driver.groovy", DRIVER.formatted("if (debug<caret>Log) log.debug \"on\""));
        assertInstanceOf(debugLog, PsiField.class);
        assertEquals("java.lang.Boolean", ((PsiField) debugLog).getType().getCanonicalText());
        // Cmd+click goes to the input's name
        assertTrue(debugLog.getNavigationElement().getText().contains("debugLog"));

        PsiElement switches = resolve("app.groovy", APP.formatted("switch<caret>es.each { it.currentValue(\"switch\") }"));
        assertInstanceOf(switches, PsiField.class);
        assertEquals("java.util.List<com.hubitat.app.DeviceWrapper>", ((PsiField) switches).getType().getCanonicalText());

        // a typed variable completes like one: switches is a list of devices
        assertResolvesTo(APP, "switches.each { it.currentVal<caret>ue(\"switch\") }", "DeviceWrapper");

        // only the file's own inputs
        assertNull(resolve("driver2.groovy", DRIVER.formatted("if (switch<caret>es) log.debug \"on\"")));
    }

    public void testAutoImport() {
        String noImports = DRIVER.replace("import hubitat.device.HubAction\nimport hubitat.device.Protocol\n", "");
        assertFalse(noImports.contains("import "));
        myFixture.configureByText("driver.groovy", noImports.formatted("def action = new HubAct<caret>"));
        myFixture.complete(CompletionType.BASIC, 2);
        LookupElement[] items = myFixture.getLookupElements();
        if (items != null) {
            LookupElement hubAction = null;
            for (LookupElement item : items) {
                if (item.getLookupString().equals("HubAction")) hubAction = item;
                // the plugin's own API classes are never offered
                assertFalse(item.getLookupString(), item.getLookupString().endsWith("Api"));
            }
            assertNotNull("HubAction offered", hubAction);
            myFixture.getLookup().setCurrentItem(hubAction);
            myFixture.finishLookup(Lookup.NORMAL_SELECT_CHAR);
        }
        assertTrue(myFixture.getEditor().getDocument().getText().contains("import hubitat.device.HubAction"));
    }

    /** Settings → Tools → Hubitat → Enable code completion: applies to an open file right away, both ways */
    public void testTurnedOff() {
        HubitatSettingsState state = HubitatSettingsState.getInstance();
        String text = DRIVER.formatted("send<caret>Event(name: \"switch\", value: debugLog)");
        try {
            assertNotNull(resolve("driver.groovy", text));

            state.changeCodeCompletion(false);
            assertNull(resolveAtCaret());
            int debugLog = myFixture.getFile().getText().indexOf("debugLog)");
            assertNull(myFixture.getFile().findReferenceAt(debugLog).resolve());
            int hubAction = myFixture.getFile().getText().indexOf("HubAction");
            assertNull(myFixture.getFile().findReferenceAt(hubAction).resolve());
            assertEmpty(HubitatStubs.importableClasses());

            state.changeCodeCompletion(true);
            assertNotNull(resolveAtCaret());
            assertNotNull(myFixture.getFile().findReferenceAt(hubAction).resolve());
        } finally {
            state.changeCodeCompletion(true);
        }
    }

    /** options maps: input name: "x", <caret> offers title, defaultValue.. */
    public void testNamedArguments() {
        myFixture.configureByText("driver.groovy", DRIVER.formatted("sendEvent(name: \"switch\", <caret>)"));
        myFixture.completeBasic();
        List<String> strings = myFixture.getLookupElementStrings();
        assertNotNull(strings);
        assertContainsElements(strings, "value", "descriptionText", "isStateChange");

        myFixture.configureByText("driver2.groovy", DRIVER.replace("input name: \"debugLog\", type: \"bool\",",
                "input name: \"debugLog\", type: \"bool\", <caret>").formatted(""));
        myFixture.completeBasic();
        strings = myFixture.getLookupElementStrings();
        assertNotNull(strings);
        assertContainsElements(strings, "defaultValue", "required");
    }

    /** Z-Wave: zwave.<commandClass>.<command>(), the command classes zwaveEvent() takes, and their fields */
    public void testZwave() {
        assertResolvesTo(DRIVER, "zwa<caret>ve.batteryV1.batteryGet().format()", "DriverApi");
        assertResolvesTo(DRIVER, "zwave.batteryV<caret>1.batteryGet().format()", "Zwave");
        assertResolvesTo(DRIVER, "zwave.batteryV1.batteryG<caret>et().format()", "BatteryV1");
        assertResolvesTo(DRIVER, "zwave.batteryV1.batteryGet().form<caret>at()", "Command");
        assertResolvesTo(DRIVER, "zwave.switchMultilevelV3.switchMultilevelSet(value: 50).form<caret>at()", "Command");
        assertResolvesTo(DRIVER, "zwave.multiChannelV3.multiChannelCmdEncap(destinationEndPoint: 1)"
                + ".encapsul<caret>ate(zwave.basicV1.basicGet())", "MultiChannelCmdEncap");
        assertResolvesTo(DRIVER, "zwave.par<caret>se(\"x\", [0x80: 1])", "Zwave");
        assertResolvesTo(DRIVER, "zwaveSecure<caret>Encap(zwave.basicV1.basicGet())", "DriverApi");

        String handler = DRIVER.formatted("") + """
                def zwaveEvent(hubitat.zwave.commands.batteryv1.BatteryReport cmd) {
                    %s
                }
                """;
        assertResolvesTo(handler.formatted("cmd.batteryLev<caret>el"), "", "BatteryReport");

        String imported = "import hubitat.zwave.commands.batteryv1.BatteryReport\n" + handler.replace(
                "hubitat.zwave.commands.batteryv1.BatteryReport", "BatteryReport");
        assertResolvesTo(imported.formatted("cmd.batteryLev<caret>el"), "", "BatteryReport");
        assertResolvesTo(imported.replace("def zwaveEvent(BatteryReport", "def zwaveEvent(BatteryRep<caret>ort")
                .formatted(""), "", "BatteryReport");
    }

    /** a Z-Wave command's fields are its named arguments: zwave.basicV1.basicSet(<caret>) offers value */
    public void testZwaveNamedArguments() {
        myFixture.configureByText("driver.groovy", DRIVER.formatted("zwave.basicV1.basicSet(<caret>)"));
        myFixture.completeBasic();
        List<String> strings = myFixture.getLookupElementStrings();
        assertNotNull(strings);
        assertContainsElements(strings, "value");

        myFixture.configureByText("driver2.groovy", DRIVER.formatted("zwave.configurationV2.configurationSet(<caret>)"));
        myFixture.completeBasic();
        strings = myFixture.getLookupElementStrings();
        assertNotNull(strings);
        assertContainsElements(strings, "parameterNumber", "scaledConfigurationValue", "size");
    }

    /** the zwave.xxxV1 factory classes aren't Hubitat classes: never offered for import */
    public void testZwaveFactoriesNotImportable() {
        for (String name : HubitatStubs.importableClasses()) {
            assertFalse(name, name.startsWith(HubitatStubs.ZWAVE_FACTORY_PACKAGE));
        }
        assertContainsElements(HubitatStubs.importableClasses(), "hubitat.zwave.commands.batteryv1.BatteryReport",
                "hubitat.zigbee.Zigbee", "hubitat.helper.HexUtils");
    }

    public void testZigbeeAndInterfaces() {
        assertResolvesTo(DRIVER, "zigbee.readAttr<caret>ibute(0x0006, 0x0000)", "Zigbee");
        assertResolvesTo(DRIVER, "zigbee.parseDescriptionAs<caret>Map(\"x\")", "Zigbee");
        assertResolvesTo(DRIVER, "interfaces.webSocket.conn<caret>ect(\"ws://x\")", "WebSocket");
        assertResolvesTo(DRIVER, "interfaces.mqtt.publi<caret>sh(\"t\", \"p\")", "Mqtt");
        assertResolvesTo(DRIVER, "sendHubCommand(new hubitat.device.HubMultiAction([\"x\"], Protocol.ZWA<caret>VE))",
                "Protocol");
    }

    /** methods the hub calls by name aren't reported as unused; others still are */
    public void testCallbacksNotUnused() {
        myFixture.enableInspections(new org.jetbrains.plugins.groovy.codeInspection.GroovyUnusedDeclarationInspection());
        myFixture.configureByText("driver.groovy", DRIVER.formatted("runIn(1800, \"logsOff\")") + """
                def off() {}
                def parse(String description) {}
                def updated() {}
                def logsOff() {}
                def launchApp(String app) {}
                def neverCalled() {}
                """);
        List<String> unused = new java.util.ArrayList<>();
        for (com.intellij.codeInsight.daemon.impl.HighlightInfo info : myFixture.doHighlighting()) {
            String text = info.getText();
            if (info.getDescription() != null && info.getDescription().toLowerCase().contains("unused")) unused.add(text);
        }
        assertContainsElements(unused, "neverCalled");
        assertDoesntContain(unused, "on", "off", "parse", "updated", "logsOff", "launchApp");
    }

    /** a library has no definition(..): it gets both APIs */
    public void testLibraryFile() {
        String library = """
                library(name: "Utils", namespace: "test", author: "me", description: "x")

                def helper() {
                    %s
                }
                """;
        assertResolvesTo(library, "lo<caret>g.debug \"x\"", "CommonApi");
        assertResolvesTo(library, "send<caret>Event(name: \"x\", value: 1)", "DriverApi");
        assertResolvesTo(library, "subscr<caret>ibe(location, \"mode\", \"h\")", "AppApi");
    }

    /** a plain Groovy file (no definition(..)) gets nothing */
    public void testOtherGroovyFilesUntouched() {
        String script = """
                import hubitat.device.HubAction
                def run() {
                    %s
                }
                """;
        assertNull(resolve("plain.groovy", script.formatted("send<caret>Event(name: \"x\", value: 1)")));
        assertNull(resolve("plain2.groovy", script.replace("Hub", "Hub<caret>").formatted("")));
        // inputs only count in a Hubitat file
        assertNull(resolve("plain3.groovy", script.formatted("input \"x\", \"bool\"\n    if (<caret>x) println 1")));

        // NOTE: first invocation only; a second one searches every library (IntelliJ's design), the stubs included
        myFixture.configureByText("plain4.groovy", "def action = new HubAct<caret>");
        myFixture.complete(CompletionType.BASIC, 1);
        List<String> strings = myFixture.getLookupElementStrings();
        if (strings != null) assertDoesntContain(strings, "HubAction");
        assertFalse(myFixture.getEditor().getDocument().getText().contains("import hubitat"));
    }

    private void assertResolvesTo(String template, String body, String expectedClass) {
        String fileName = (template == APP ? "app" : "driver") + getTestName(false) + ".groovy";
        String text = template.contains("%s") ? template.formatted(body) : template;
        PsiElement element = resolve(fileName, text);
        assertNotNull("unresolved: " + caretLine(text), element);
        if (expectedClass == null) return;
        PsiClass owner = element instanceof PsiClass ? (PsiClass) element : ((PsiMember) element).getContainingClass();
        assertNotNull(owner);
        assertEquals(expectedClass, owner.getName());
    }

    private static String caretLine(String text) {
        for (String line : text.split("\n")) {
            if (line.contains("<caret>")) return line.trim();
        }
        return text;
    }

    private PsiElement resolve(String fileName, String text) {
        myFixture.configureByText(fileName, text);
        return resolveAtCaret();
    }

    private PsiElement resolveAtCaret() {
        PsiReference ref = myFixture.getFile().findReferenceAt(myFixture.getCaretOffset());
        if (ref == null) return null;
        if (ref instanceof PsiPolyVariantReference) {
            ResolveResult[] results = ((PsiPolyVariantReference) ref).multiResolve(false);
            for (ResolveResult result : results) {
                if (result.isValidResult() && result.getElement() != null) return result.getElement();
            }
            return null;
        }
        return ref.resolve();
    }
}
