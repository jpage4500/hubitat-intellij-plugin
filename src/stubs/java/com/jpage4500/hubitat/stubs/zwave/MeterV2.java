package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.meterv2.MeterGet;
import hubitat.zwave.commands.meterv2.MeterReport;
import hubitat.zwave.commands.meterv2.MeterReset;
import hubitat.zwave.commands.meterv2.MeterSupportedGet;
import hubitat.zwave.commands.meterv2.MeterSupportedReport;

import java.util.Map;

/** zwave.meterV2: the commands of Z-Wave command class meterv2, eg: zwave.meterV2.meterGet() */
public abstract class MeterV2 {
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
