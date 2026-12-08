package com.jpage4500.hubitat;

/**
 * "Quick Install to Hubitat" - meant for a keyboard shortcut (Settings → Keymap); not on the toolbar
 * <p>
 * Installs in the background when the hub IP and app/driver type are already known (header comments, or what was
 * picked last time for this file) and reports the result as a notification. Otherwise falls back to the dialog.
 */
public class HubitatQuickAction extends HubitatAction {
    /** must match plugin.xml */
    public static final String ID = "HubitatQuickAction";
    public static final String TEXT = "Quick Install to Hubitat";

    public HubitatQuickAction() {
        super(true);
    }
}
