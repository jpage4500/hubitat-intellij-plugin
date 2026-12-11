package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.doorlockloggingv1.DoorLockLoggingRecordsSupportedReport;
import hubitat.zwave.commands.doorlockloggingv1.RecordGet;
import hubitat.zwave.commands.doorlockloggingv1.RecordReport;

import java.util.Map;

/** zwave.doorLockLoggingV1: the commands of Z-Wave command class doorlockloggingv1, eg: zwave.doorLockLoggingV1.doorLockLoggingRecordsSupportedReport() */
public abstract class DoorLockLoggingV1 {
    public abstract DoorLockLoggingRecordsSupportedReport doorLockLoggingRecordsSupportedReport();

    public abstract DoorLockLoggingRecordsSupportedReport doorLockLoggingRecordsSupportedReport(Map<String, Object> properties);

    public abstract RecordGet recordGet();

    public abstract RecordGet recordGet(Map<String, Object> properties);

    public abstract RecordReport recordReport();

    public abstract RecordReport recordReport(Map<String, Object> properties);
}
