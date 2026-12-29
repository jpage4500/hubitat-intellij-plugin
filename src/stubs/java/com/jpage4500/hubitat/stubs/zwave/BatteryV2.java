package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.batteryv2.BatteryGet;
import hubitat.zwave.commands.batteryv2.BatteryHealthGet;
import hubitat.zwave.commands.batteryv2.BatteryHealthReport;
import hubitat.zwave.commands.batteryv2.BatteryReport;

import java.util.Map;

/** zwave.batteryV2: the commands of Z-Wave command class batteryv2, eg: zwave.batteryV2.batteryGet() */
public abstract class BatteryV2 {
    public abstract BatteryGet batteryGet();

    public abstract BatteryGet batteryGet(Map<String, Object> properties);

    public abstract BatteryHealthGet batteryHealthGet();

    public abstract BatteryHealthGet batteryHealthGet(Map<String, Object> properties);

    public abstract BatteryHealthReport batteryHealthReport();

    public abstract BatteryHealthReport batteryHealthReport(Map<String, Object> properties);

    public abstract BatteryReport batteryReport();

    public abstract BatteryReport batteryReport(Map<String, Object> properties);
}
