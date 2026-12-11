package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.batteryv3.BatteryGet;
import hubitat.zwave.commands.batteryv3.BatteryHealthGet;
import hubitat.zwave.commands.batteryv3.BatteryHealthReport;
import hubitat.zwave.commands.batteryv3.BatteryReport;

import java.util.Map;

/** zwave.batteryV3: the commands of Z-Wave command class batteryv3, eg: zwave.batteryV3.batteryGet() */
public abstract class BatteryV3 {
    public abstract BatteryGet batteryGet();

    public abstract BatteryGet batteryGet(Map<String, Object> properties);

    public abstract BatteryHealthGet batteryHealthGet();

    public abstract BatteryHealthGet batteryHealthGet(Map<String, Object> properties);

    public abstract BatteryHealthReport batteryHealthReport();

    public abstract BatteryHealthReport batteryHealthReport(Map<String, Object> properties);

    public abstract BatteryReport batteryReport();

    public abstract BatteryReport batteryReport(Map<String, Object> properties);
}
