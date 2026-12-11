package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.doorlockv4.DoorLockCapabilitiesGet;
import hubitat.zwave.commands.doorlockv4.DoorLockCapabilitiesReport;
import hubitat.zwave.commands.doorlockv4.DoorLockConfigurationGet;
import hubitat.zwave.commands.doorlockv4.DoorLockConfigurationReport;
import hubitat.zwave.commands.doorlockv4.DoorLockConfigurationSet;
import hubitat.zwave.commands.doorlockv4.DoorLockOperationGet;
import hubitat.zwave.commands.doorlockv4.DoorLockOperationReport;
import hubitat.zwave.commands.doorlockv4.DoorLockOperationSet;

import java.util.Map;

/** zwave.doorLockV4: the commands of Z-Wave command class doorlockv4, eg: zwave.doorLockV4.doorLockCapabilitiesGet() */
public abstract class DoorLockV4 {
    public abstract DoorLockCapabilitiesGet doorLockCapabilitiesGet();

    public abstract DoorLockCapabilitiesGet doorLockCapabilitiesGet(Map<String, Object> properties);

    public abstract DoorLockCapabilitiesReport doorLockCapabilitiesReport();

    public abstract DoorLockCapabilitiesReport doorLockCapabilitiesReport(Map<String, Object> properties);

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
