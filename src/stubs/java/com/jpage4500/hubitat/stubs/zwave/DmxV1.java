package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.dmxv1.DmxAddressGet;
import hubitat.zwave.commands.dmxv1.DmxAddressReport;
import hubitat.zwave.commands.dmxv1.DmxAddressSet;
import hubitat.zwave.commands.dmxv1.DmxCapabilityGet;
import hubitat.zwave.commands.dmxv1.DmxCapabilityReport;
import hubitat.zwave.commands.dmxv1.DmxData;
import hubitat.zwave.commands.dmxv1.DoorLockLoggingRecordsSupportedGet;

import java.util.Map;

/** zwave.dmxV1: the commands of Z-Wave command class dmxv1, eg: zwave.dmxV1.dmxAddressGet() */
public abstract class DmxV1 {
    public abstract DmxAddressGet dmxAddressGet();

    public abstract DmxAddressGet dmxAddressGet(Map<String, Object> properties);

    public abstract DmxAddressReport dmxAddressReport();

    public abstract DmxAddressReport dmxAddressReport(Map<String, Object> properties);

    public abstract DmxAddressSet dmxAddressSet();

    public abstract DmxAddressSet dmxAddressSet(Map<String, Object> properties);

    public abstract DmxCapabilityGet dmxCapabilityGet();

    public abstract DmxCapabilityGet dmxCapabilityGet(Map<String, Object> properties);

    public abstract DmxCapabilityReport dmxCapabilityReport();

    public abstract DmxCapabilityReport dmxCapabilityReport(Map<String, Object> properties);

    public abstract DmxData dmxData();

    public abstract DmxData dmxData(Map<String, Object> properties);

    public abstract DoorLockLoggingRecordsSupportedGet doorLockLoggingRecordsSupportedGet();

    public abstract DoorLockLoggingRecordsSupportedGet doorLockLoggingRecordsSupportedGet(Map<String, Object> properties);
}
