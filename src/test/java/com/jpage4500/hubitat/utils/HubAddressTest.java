package com.jpage4500.hubitat.utils;

import com.jpage4500.hubitat.settings.HubConfig;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class HubAddressTest {
    @Test
    void validAddresses() {
        assertTrue(TextUtils.isValidHubAddress("192.168.0.200"));
        assertTrue(TextUtils.isValidHubAddress("192.168.0.200:8080"));
        assertTrue(TextUtils.isValidHubAddress("hubitat.local"));
        assertTrue(TextUtils.isValidHubAddress("my-hub:8443"));
    }

    @Test
    void invalidAddresses() {
        assertFalse(TextUtils.isValidHubAddress(""));
        assertFalse(TextUtils.isValidHubAddress(null));
        assertFalse(TextUtils.isValidHubAddress("999.1.1.1"));
        assertFalse(TextUtils.isValidHubAddress("192.168.0.200:99999"));
        assertFalse(TextUtils.isValidHubAddress("http://192.168.0.200"));
        assertFalse(TextUtils.isValidHubAddress("192.168.0.200/"));
        assertFalse(TextUtils.isValidHubAddress("my hub"));
    }

    @Test
    void baseUrl() {
        assertEquals("http://192.168.0.200", HubConfig.baseUrl("192.168.0.200", false));
        assertEquals("http://192.168.0.200:8080", HubConfig.baseUrl("192.168.0.200:8080", false));
        assertEquals("https://192.168.0.200:8443", HubConfig.baseUrl("192.168.0.200", true));
        assertEquals("https://192.168.0.200:443", HubConfig.baseUrl("192.168.0.200:443", true));
    }
}
