package com.jpage4500.hubitat.settings;

import com.intellij.credentialStore.CredentialAttributes;
import com.intellij.credentialStore.CredentialAttributesKt;
import com.intellij.credentialStore.Credentials;
import com.intellij.ide.passwordSafe.PasswordSafe;
import com.jpage4500.hubitat.utils.TextUtils;

/**
 * Hub login security passwords, kept in the IDE's password safe (keychain), one per hub address.
 * NOTE: the password safe can be slow (it may ask the OS keychain): prefer calling this off the EDT
 */
public final class HubCredentials {
    private HubCredentials() {
    }

    private static CredentialAttributes attributes(String address) {
        return new CredentialAttributes(CredentialAttributesKt.generateServiceName("Hubitat", address));
    }

    /** @return saved password or null */
    public static String getPassword(String address) {
        if (TextUtils.isEmpty(address)) return null;
        return PasswordSafe.getInstance().getPassword(attributes(address));
    }

    /** @param password null or empty removes it */
    public static void setPassword(String address, String username, String password) {
        if (TextUtils.isEmpty(address)) return;
        Credentials credentials = TextUtils.isEmpty(password) ? null : new Credentials(username, password);
        PasswordSafe.getInstance().set(attributes(address), credentials);
    }
}
