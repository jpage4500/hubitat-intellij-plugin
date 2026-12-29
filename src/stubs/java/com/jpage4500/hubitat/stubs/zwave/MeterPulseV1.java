package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.meterpulsev1.MeterPulseGet;
import hubitat.zwave.commands.meterpulsev1.MeterPulseReport;

import java.util.Map;

/** zwave.meterPulseV1: the commands of Z-Wave command class meterpulsev1, eg: zwave.meterPulseV1.meterPulseGet() */
public abstract class MeterPulseV1 {
    public abstract MeterPulseGet meterPulseGet();

    public abstract MeterPulseGet meterPulseGet(Map<String, Object> properties);

    public abstract MeterPulseReport meterPulseReport();

    public abstract MeterPulseReport meterPulseReport(Map<String, Object> properties);
}
