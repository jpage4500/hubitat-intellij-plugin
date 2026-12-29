package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.doorlockv3.DoorLockConfigurationGet;
import hubitat.zwave.commands.doorlockv3.DoorLockConfigurationReport;
import hubitat.zwave.commands.doorlockv3.DoorLockConfigurationSet;
import hubitat.zwave.commands.doorlockv3.DoorLockOperationGet;
import hubitat.zwave.commands.doorlockv3.DoorLockOperationReport;
import hubitat.zwave.commands.doorlockv3.DoorLockOperationSet;

import java.util.Map;

/** zwave.doorLockV3: the commands of Z-Wave command class doorlockv3, eg: zwave.doorLockV3.doorLockConfigurationGet() */
public abstract class DoorLockV3 {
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
