package com.jpage4500.hubitat.settings;

import com.jpage4500.hubitat.utils.TextUtils;

import java.util.Objects;

/**
 * A saved hub (Settings → Tools → Hubitat): its address and how to connect. Persisted in HubitatSettingsState.
 * <p>
 * The password for hub login security is not stored here but in the IDE's password safe (HubCredentials).
 */
public class HubConfig {
    /** default HTTPS port of a hub (HTTP uses the default port 80) */
    public static final int HTTPS_PORT = 8443;

    /** IP address or host name, optionally with a port: 192.168.0.200, hubitat.local:8080 */
    public String address = "";
    public boolean https;
    /** accept the hub's self-signed certificate (only used with https) */
    public boolean ignoreCertErrors = true;
    /** Hub Login Security user name; empty = no login */
    public String username = "";

    /** for XmlSerializer */
    public HubConfig() {
    }

    public HubConfig(String address) {
        this.address = address;
    }

    public HubConfig copy() {
        HubConfig copy = new HubConfig(address);
        copy.https = https;
        copy.ignoreCertErrors = ignoreCertErrors;
        copy.username = username;
        return copy;
    }

    public boolean loginEnabled() {
        return TextUtils.notEmpty(username);
    }

    /**
     * @return http://192.168.0.200 or https://192.168.0.200:8443 - no trailing slash
     */
    public String baseUrl() {
        return baseUrl(address, https);
    }

    public static String baseUrl(String address, boolean https) {
        String host = address == null ? "" : address.trim();
        if (!https) return "http://" + host;
        return "https://" + host + (TextUtils.hasPort(host) ? "" : ":" + HTTPS_PORT);
    }

    /** what the hub list in settings shows: "192.168.0.200 (HTTPS, login: admin)" */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder(address);
        if (https || loginEnabled()) {
            sb.append(" (");
            if (https) sb.append("HTTPS");
            if (https && loginEnabled()) sb.append(", ");
            if (loginEnabled()) sb.append("login: ").append(username);
            sb.append(")");
        }
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof HubConfig other)) return false;
        return https == other.https && ignoreCertErrors == other.ignoreCertErrors
                && Objects.equals(address, other.address) && Objects.equals(username, other.username);
    }

    @Override
    public int hashCode() {
        return Objects.hash(address, https, ignoreCertErrors, username);
    }
}
