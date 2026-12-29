package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.clockv1.ClockGet;
import hubitat.zwave.commands.clockv1.ClockReport;
import hubitat.zwave.commands.clockv1.ClockSet;

import java.util.Map;

/** zwave.clockV1: the commands of Z-Wave command class clockv1, eg: zwave.clockV1.clockGet() */
public abstract class ClockV1 {
    public abstract ClockGet clockGet();

    public abstract ClockGet clockGet(Map<String, Object> properties);

    public abstract ClockReport clockReport();

    public abstract ClockReport clockReport(Map<String, Object> properties);

    public abstract ClockSet clockSet();

    public abstract ClockSet clockSet(Map<String, Object> properties);
}
