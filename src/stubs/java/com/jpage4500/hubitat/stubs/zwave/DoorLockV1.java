package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.doorlockv1.DoorLockConfigurationGet;
import hubitat.zwave.commands.doorlockv1.DoorLockConfigurationReport;
import hubitat.zwave.commands.doorlockv1.DoorLockConfigurationSet;
import hubitat.zwave.commands.doorlockv1.DoorLockOperationGet;
import hubitat.zwave.commands.doorlockv1.DoorLockOperationReport;
import hubitat.zwave.commands.doorlockv1.DoorLockOperationSet;

import java.util.Map;

/** zwave.doorLockV1: the commands of Z-Wave command class doorlockv1, eg: zwave.doorLockV1.doorLockConfigurationGet() */
public abstract class DoorLockV1 {
    public abstract DoorLockConfigurationGet doorLockConfigurationGet();

    public abstract DoorLockConfigurationGet doorLockConfigurationGet(Map<String, Object> properties);

    public abstract DoorLockConfigurationReport doorLockConfigurationReport();

    public abstract DoorLockConfigurationReport doorLockConfigurationReport(Map<String, Object> properties);

    public abstract DoorLockConfigurationSet doorLockConfigurationSet();

    public abstract DoorLockConfigurationSet doorLockConfigurationSet(Map<String, Object> properties);

    public abstract DoorLockOperationGet doorLockOperationGet();

    public abstract DoorLockOperationGet doorLockOperationGet(Map<String, Object> properties);

    public abstract DoorLockOperationReport doorLockOperationReport();

    public abstract DoorLockOperationReport doorLockOperationReport(Map<String, Object> properties);

    public abstract DoorLockOperationSet doorLockOperationSet();

    public abstract DoorLockOperationSet doorLockOperationSet(Map<String, Object> properties);
}
