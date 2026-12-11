package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.entrycontrolv1.EntryControlConfigurationGet;
import hubitat.zwave.commands.entrycontrolv1.EntryControlConfigurationReport;
import hubitat.zwave.commands.entrycontrolv1.EntryControlConfigurationSet;
import hubitat.zwave.commands.entrycontrolv1.EntryControlEventSupportedGet;
import hubitat.zwave.commands.entrycontrolv1.EntryControlEventSupportedReport;
import hubitat.zwave.commands.entrycontrolv1.EntryControlKeySupportedGet;
import hubitat.zwave.commands.entrycontrolv1.EntryControlKeySupportedReport;
import hubitat.zwave.commands.entrycontrolv1.EntryControlNotification;

import java.util.Map;

/** zwave.entryControlV1: the commands of Z-Wave command class entrycontrolv1, eg: zwave.entryControlV1.entryControlConfigurationGet() */
public abstract class EntryControlV1 {
    public abstract EntryControlConfigurationGet entryControlConfigurationGet();

    public abstract EntryControlConfigurationGet entryControlConfigurationGet(Map<String, Object> properties);

    public abstract EntryControlConfigurationReport entryControlConfigurationReport();

    public abstract EntryControlConfigurationReport entryControlConfigurationReport(Map<String, Object> properties);

    public abstract EntryControlConfigurationSet entryControlConfigurationSet();

    public abstract EntryControlConfigurationSet entryControlConfigurationSet(Map<String, Object> properties);

    public abstract EntryControlEventSupportedGet entryControlEventSupportedGet();

    public abstract EntryControlEventSupportedGet entryControlEventSupportedGet(Map<String, Object> properties);

    public abstract EntryControlEventSupportedReport entryControlEventSupportedReport();

    public abstract EntryControlEventSupportedReport entryControlEventSupportedReport(Map<String, Object> properties);

    public abstract EntryControlKeySupportedGet entryControlKeySupportedGet();

    public abstract EntryControlKeySupportedGet entryControlKeySupportedGet(Map<String, Object> properties);

    public abstract EntryControlKeySupportedReport entryControlKeySupportedReport();

    public abstract EntryControlKeySupportedReport entryControlKeySupportedReport(Map<String, Object> properties);

    public abstract EntryControlNotification entryControlNotification();

    public abstract EntryControlNotification entryControlNotification(Map<String, Object> properties);
}
