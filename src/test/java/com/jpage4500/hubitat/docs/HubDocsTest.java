package com.jpage4500.hubitat.docs;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class HubDocsTest {
    static String resource(String name) throws IOException {
        try (InputStream in = HubDocsTest.class.getResourceAsStream("/hub-docs/" + name)) {
            return new String(in.readAllBytes(), StandardCharsets.UTF_8);
        }
    }

    @Test
    void parseIndex() throws IOException {
        HubDocs.Catalog catalog = HubDocs.parseIndex(resource("index.json"));
        assertEquals("2.5.2.100", catalog.firmwareVersion);
        assertEquals("r1", catalog.contentRevision);
        // a page id that isn't a safe file name is dropped
        assertFalse(catalog.pageIds().contains("../evil"));
        assertEquals(4, catalog.pageIds().size());
    }

    @Test
    void lookupFollowsExtendedPages() throws IOException {
        HubDocs.Catalog catalog = HubDocs.parseIndex(resource("index.json"));
        List<HubDocs.Member> runIn = catalog.lookup(HubDocs.DRIVER_CLASSES, "runIn", false);
        assertEquals(1, runIn.size());
        assertEquals("baseExecutor", runIn.get(0).pageId());

        assertEquals(2, catalog.lookup(HubDocs.APP_CLASSES, "subscribe", false).size());
        assertTrue(catalog.lookup(HubDocs.DRIVER_CLASSES, "subscribe", false).isEmpty());
        assertEquals(1, catalog.lookup(List.of("com.hubitat.app.DeviceWrapper"), "currentValue", false).size());
    }

    @Test
    void propertyFallsBackToGetter() throws IOException {
        HubDocs.Catalog catalog = HubDocs.parseIndex(resource("index.json"));
        assertEquals("device", catalog.lookup(HubDocs.DRIVER_CLASSES, "device", true).get(0).name());
        assertEquals("getLog", catalog.lookup(HubDocs.DRIVER_CLASSES, "log", true).get(0).name());
        // a method name doesn't fall back
        assertTrue(catalog.lookup(HubDocs.DRIVER_CLASSES, "log", false).isEmpty());
    }

    @Test
    void parsePage() throws IOException {
        Map<String, String> page = HubDocs.parsePage(resource("baseExecutor.json"));
        assertTrue(page.get("baseExecutor.runIn").contains("after the delay"));
    }

    @Test
    void unsupportedOrBrokenFiles() {
        assertThrows(IllegalArgumentException.class, () -> HubDocs.parseIndex("{\"schemaVersion\": 2}"));
        assertThrows(IllegalArgumentException.class, () -> HubDocs.parseIndex("<html>login</html>"));
        assertThrows(IllegalArgumentException.class, () -> HubDocs.parseIndex(""));
    }
}
