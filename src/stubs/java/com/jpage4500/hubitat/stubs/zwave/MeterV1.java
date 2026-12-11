package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.meterv1.MeterGet;
import hubitat.zwave.commands.meterv1.MeterReport;

import java.util.Map;

/** zwave.meterV1: the commands of Z-Wave command class meterv1, eg: zwave.meterV1.meterGet() */
public abstract class MeterV1 {
    public abstract MeterGet meterGet();

    public abstract MeterGet meterGet(Map<String, Object> properties);

    public abstract MeterReport meterReport();

    public abstract MeterReport meterReport(Map<String, Object> properties);
}
