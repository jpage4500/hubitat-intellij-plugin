package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.meterv4.MeterGet;
import hubitat.zwave.commands.meterv4.MeterReport;
import hubitat.zwave.commands.meterv4.MeterReset;
import hubitat.zwave.commands.meterv4.MeterSupportedGet;
import hubitat.zwave.commands.meterv4.MeterSupportedReport;

import java.util.Map;

/** zwave.meterV4: the commands of Z-Wave command class meterv4, eg: zwave.meterV4.meterGet() */
public abstract class MeterV4 {
    public abstract MeterGet meterGet();

    public abstract MeterGet meterGet(Map<String, Object> properties);

    public abstract MeterReport meterReport();

    public abstract MeterReport meterReport(Map<String, Object> properties);

    public abstract MeterReset meterReset();

    public abstract MeterReset meterReset(Map<String, Object> properties);

    public abstract MeterSupportedGet meterSupportedGet();

    public abstract MeterSupportedGet meterSupportedGet(Map<String, Object> properties);

    public abstract MeterSupportedReport meterSupportedReport();

    public abstract MeterSupportedReport meterSupportedReport(Map<String, Object> properties);
}
