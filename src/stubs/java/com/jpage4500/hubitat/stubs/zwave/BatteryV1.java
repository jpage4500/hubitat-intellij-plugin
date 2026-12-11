package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.batteryv1.BatteryGet;
import hubitat.zwave.commands.batteryv1.BatteryReport;

import java.util.Map;

/** zwave.batteryV1: the commands of Z-Wave command class batteryv1, eg: zwave.batteryV1.batteryGet() */
public abstract class BatteryV1 {
    public abstract BatteryGet batteryGet();

    public abstract BatteryGet batteryGet(Map<String, Object> properties);

    public abstract BatteryReport batteryReport();

    public abstract BatteryReport batteryReport(Map<String, Object> properties);
}
