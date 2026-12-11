package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.languagev1.LanguageGet;
import hubitat.zwave.commands.languagev1.LanguageReport;
import hubitat.zwave.commands.languagev1.LanguageSet;

import java.util.Map;

/** zwave.languageV1: the commands of Z-Wave command class languagev1, eg: zwave.languageV1.languageGet() */
public abstract class LanguageV1 {
    public abstract LanguageGet languageGet();

    public abstract LanguageGet languageGet(Map<String, Object> properties);

    public abstract LanguageReport languageReport();

    public abstract LanguageReport languageReport(Map<String, Object> properties);

    public abstract LanguageSet languageSet();

    public abstract LanguageSet languageSet(Map<String, Object> properties);
}
