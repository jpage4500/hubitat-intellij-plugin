package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.metertblconfigv1.MeterTblTablePointAdmNoSet;

import java.util.Map;

/** zwave.meterTblConfigV1: the commands of Z-Wave command class metertblconfigv1, eg: zwave.meterTblConfigV1.meterTblTablePointAdmNoSet() */
public abstract class MeterTblConfigV1 {
    public abstract MeterTblTablePointAdmNoSet meterTblTablePointAdmNoSet();

    public abstract MeterTblTablePointAdmNoSet meterTblTablePointAdmNoSet(Map<String, Object> properties);
}
