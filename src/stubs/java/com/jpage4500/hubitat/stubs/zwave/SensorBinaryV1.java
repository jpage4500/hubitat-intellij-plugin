package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.sensorbinaryv1.SensorBinaryGet;
import hubitat.zwave.commands.sensorbinaryv1.SensorBinaryReport;

import java.util.Map;

/** zwave.sensorBinaryV1: the commands of Z-Wave command class sensorbinaryv1, eg: zwave.sensorBinaryV1.sensorBinaryGet() */
public abstract class SensorBinaryV1 {
    public abstract SensorBinaryGet sensorBinaryGet();

    public abstract SensorBinaryGet sensorBinaryGet(Map<String, Object> properties);

    public abstract SensorBinaryReport sensorBinaryReport();

    public abstract SensorBinaryReport sensorBinaryReport(Map<String, Object> properties);
}
