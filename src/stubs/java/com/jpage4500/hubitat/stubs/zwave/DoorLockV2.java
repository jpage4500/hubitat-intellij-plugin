package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.doorlockv2.DoorLockConfigurationGet;
import hubitat.zwave.commands.doorlockv2.DoorLockConfigurationReport;
import hubitat.zwave.commands.doorlockv2.DoorLockConfigurationSet;
import hubitat.zwave.commands.doorlockv2.DoorLockOperationGet;
import hubitat.zwave.commands.doorlockv2.DoorLockOperationReport;
import hubitat.zwave.commands.doorlockv2.DoorLockOperationSet;

import java.util.Map;

/** zwave.doorLockV2: the commands of Z-Wave command class doorlockv2, eg: zwave.doorLockV2.doorLockConfigurationGet() */
public abstract class DoorLockV2 {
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
