package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.meterv5.MeterGet;
import hubitat.zwave.commands.meterv5.MeterReport;
import hubitat.zwave.commands.meterv5.MeterReset;
import hubitat.zwave.commands.meterv5.MeterSupportedGet;
import hubitat.zwave.commands.meterv5.MeterSupportedReport;

import java.util.Map;

/** zwave.meterV5: the commands of Z-Wave command class meterv5, eg: zwave.meterV5.meterGet() */
public abstract class MeterV5 {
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
