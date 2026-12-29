package com.jpage4500.hubitat.docs;

import com.intellij.codeInsight.documentation.DocumentationManager;
import com.intellij.openapi.projectRoots.JavaSdk;
import com.intellij.psi.PsiElement;
import com.intellij.testFramework.LightProjectDescriptor;
import com.intellij.testFramework.fixtures.BasePlatformTestCase;
import com.intellij.testFramework.fixtures.DefaultLightProjectDescriptor;
import com.jpage4500.hubitat.completion.HubitatStubsLoaderTest;
import com.jpage4500.hubitat.settings.HubConfig;
import com.jpage4500.hubitat.settings.HubitatSettingsState;

import java.util.Map;

/**
 * Quick Documentation from the hub's docs when they're downloaded, the stubs' Javadoc otherwise
 */
public class HubDocsDocumentationTest extends BasePlatformTestCase {
    private static final LightProjectDescriptor DESCRIPTOR = new DefaultLightProjectDescriptor(
            () -> JavaSdk.getInstance().createJdk("jdk", System.getProperty("java.home"), false));

    private static final String DRIVER = """
            metadata {
                definition(name: "Test Driver", namespace: "test") {
                    capability "Switch"
                }
            }

            def on() {
                %s
            }
            """;

    private String oldHubIp;
    private boolean oldHubDocs;

    @Override
    protected LightProjectDescriptor getProjectDescriptor() {
        return DESCRIPTOR;
    }

    @Override
    protected void setUp() throws Exception {
        super.setUp();
        HubitatStubsLoaderTest.loadStubs(getProject());
        HubitatSettingsState state = HubitatSettingsState.getInstance();
        oldHubIp = state.hubIp;
        oldHubDocs = state.hubDocs;
        state.hubIp = "192.168.0.250";
        state.hubDocs = true;
        HubDocs.Catalog catalog = HubDocs.parseIndex(HubDocsTest.resource("index.json"));
        Map<String, String> page = HubDocs.parsePage(HubDocsTest.resource("baseExecutor.json"));
        HubDocsService.getInstance().setForTest(HubDocsService.Docs.forTest(new HubConfig("192.168.0.250"), catalog,
                Map.of("baseExecutor", page)));
    }

    @Override
    protected void tearDown() throws Exception {
        try {
            HubitatSettingsState state = HubitatSettingsState.getInstance();
            state.hubIp = oldHubIp;
            state.hubDocs = oldHubDocs;
            HubDocsService.getInstance().setForTest(null);
        } finally {
            super.tearDown();
        }
    }

    public void testFullDescriptionFromHub() {
        String doc = quickDoc(DRIVER.formatted("run<caret>In(60, \"off\")"));
        assertTrue(doc, doc.contains("void runIn(Long delayInSeconds"));
        assertTrue(doc, doc.contains("after the delay"));
        // links in the hub's docs point at the hub
        assertTrue(doc, doc.contains("http://192.168.0.250/hub/developerDocumentation#baseExecutor.schedule"));
        assertTrue(doc, doc.contains("2.5.2.100"));
    }

    public void testSummaryWhenPageNotDownloaded() {
        String doc = quickDoc(DRIVER.formatted("send<caret>Event(name: \"switch\", value: \"on\")"));
        assertTrue(doc, doc.contains("Creates an event for this device."));
    }

    public void testPropertyAndOtherClasses() {
        String device = quickDoc(DRIVER.formatted("dev<caret>ice.currentValue(\"switch\")"));
        assertTrue(device, device.contains("The device this driver runs for."));
        String currentValue = quickDoc(DRIVER.formatted("device.currentVal<caret>ue(\"switch\")"));
        // NOTE: the summary is escaped: ' -> &#39;
        assertTrue(currentValue, currentValue.contains("current value."));
    }

    public void testStubJavadocWithoutHubDocs() {
        HubitatSettingsState.getInstance().hubDocs = false;
        String doc = quickDoc(DRIVER.formatted("send<caret>Event(name: \"switch\", value: \"on\")"));
        assertFalse(doc, doc.contains("Creates an event for this device."));
        assertTrue(doc, doc.contains("sendEvent"));
    }

    private String quickDoc(String text) {
        myFixture.configureByText("driver" + getTestName(false) + ".groovy", text);
        PsiElement original = myFixture.getFile().findElementAt(myFixture.getCaretOffset());
        PsiElement target = DocumentationManager.getInstance(getProject())
                .findTargetElement(myFixture.getEditor(), myFixture.getFile());
        assertNotNull("no target", target);
        String doc = DocumentationManager.getProviderFromElement(target, original).generateDoc(target, original);
        assertNotNull("no doc", doc);
        return doc;
    }
}
