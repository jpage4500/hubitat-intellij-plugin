package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.silencealarmv1.SensorAlarmSet;

import java.util.Map;

/** zwave.silenceAlarmV1: the commands of Z-Wave command class silencealarmv1, eg: zwave.silenceAlarmV1.sensorAlarmSet() */
public abstract class SilenceAlarmV1 {
    public abstract SensorAlarmSet sensorAlarmSet();

    public abstract SensorAlarmSet sensorAlarmSet(Map<String, Object> properties);
}
