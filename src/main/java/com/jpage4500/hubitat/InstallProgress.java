package com.jpage4500.hubitat;

/**
 * Receives status from an install. Called from a background thread - implementations must hop to the EDT
 * before touching Swing.
 * <p>
 * Implemented by the install dialog (log in the Results area) and by {@link QuickInstallProgress}
 * (status bar progress + a notification when finished).
 */
public interface InstallProgress {
    /**
     * one line of progress, using the 🔹/✅/❌ prefixes
     */
    void addResult(String text);

    /**
     * install succeeded
     */
    void done();

    /**
     * install failed; the most recent addResult() line has the reason
     */
    void failed();
}
