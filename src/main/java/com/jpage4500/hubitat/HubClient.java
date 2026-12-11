package com.jpage4500.hubitat;

import com.jpage4500.hubitat.settings.HubConfig;
import com.jpage4500.hubitat.settings.HubCredentials;
import com.jpage4500.hubitat.utils.NetworkHelper;
import com.jpage4500.hubitat.utils.TextUtils;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

/**
 * Connecting to a hub: a session per hub (cookies, HTTPS) and Hub Login Security.
 * NOTE: blocking network calls - never on the EDT
 */
public final class HubClient {
    /** the hub's login page shows this when the user name or password is wrong */
    private static final String LOGIN_FAILED_TEXT = "The login information you supplied was incorrect";
    private static final String SESSION_COOKIE = "HUBSESSION";

    private HubClient() {
    }

    /**
     * a new session (cookie store) for one hub
     * NOTE: never share one between hubs - the cookie store has no notion of host
     */
    public static NetworkHelper newSession(HubConfig hub) {
        return new NetworkHelper(hub.https && hub.ignoreCertErrors);
    }

    /**
     * Hub Login Security: the HUBSESSION cookie the login sets is sent with every request after it
     * <p>
     * POST /login?loginRedirect=%2F  username=..&password=..&submit=Login
     *
     * @return null when logged in, otherwise what went wrong
     */
    public static String login(NetworkHelper session, HubConfig hub) {
        String password = HubCredentials.getPassword(hub.address);
        if (TextUtils.isEmpty(password)) {
            return "No password saved for " + hub.address + ": add it in Settings → Tools → Hubitat";
        }
        String body = "username=" + URLEncoder.encode(hub.username, StandardCharsets.UTF_8)
                + "&password=" + URLEncoder.encode(password, StandardCharsets.UTF_8)
                + "&submit=Login";
        Map<String, String> headers = new HashMap<>();
        headers.put("Content-Type", "application/x-www-form-urlencoded; charset=UTF-8");
        headers.put("Origin", hub.baseUrl());
        NetworkHelper.HttpResponse response = session.postRequest(hub.baseUrl() + "/login?loginRedirect=%2F", body, headers);
        if (response.status == -1) {
            return "Can't reach " + hub.address + ": " + response.body;
        }
        if (response.body != null && response.body.contains(LOGIN_FAILED_TEXT)) {
            return "Login failed: wrong user name or password for " + hub.address + " (Settings → Tools → Hubitat)";
        }
        if (response.status >= 400 || !session.hasCookie(SESSION_COOKIE)) {
            return "Login failed (HTTP " + response.status + ")";
        }
        return null;
    }
}
