package com.hubitat.app;

/** An installed app: {@code app} in app code. */
public interface InstalledAppWrapper {
    Long getId();

    String getName();

    String getLabel();

    void updateLabel(String label);

    void updateSetting(String name, Object value);

    void removeSetting(String name);
}
