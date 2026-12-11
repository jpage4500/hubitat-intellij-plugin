package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.metertblpushv1.MeterTblPushConfigurationGet;
import hubitat.zwave.commands.metertblpushv1.MeterTblPushConfigurationReport;
import hubitat.zwave.commands.metertblpushv1.MeterTblPushConfigurationSet;

import java.util.Map;

/** zwave.meterTblPushV1: the commands of Z-Wave command class metertblpushv1, eg: zwave.meterTblPushV1.meterTblPushConfigurationGet() */
public abstract class MeterTblPushV1 {
    public abstract MeterTblPushConfigurationGet meterTblPushConfigurationGet();

    public abstract MeterTblPushConfigurationGet meterTblPushConfigurationGet(Map<String, Object> properties);

    public abstract MeterTblPushConfigurationReport meterTblPushConfigurationReport();

    public abstract MeterTblPushConfigurationReport meterTblPushConfigurationReport(Map<String, Object> properties);

    public abstract MeterTblPushConfigurationSet meterTblPushConfigurationSet();

    public abstract MeterTblPushConfigurationSet meterTblPushConfigurationSet(Map<String, Object> properties);
}
