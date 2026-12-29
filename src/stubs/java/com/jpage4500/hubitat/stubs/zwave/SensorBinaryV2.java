package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.sensorbinaryv2.SensorBinaryGet;
import hubitat.zwave.commands.sensorbinaryv2.SensorBinaryReport;
import hubitat.zwave.commands.sensorbinaryv2.SensorBinarySupportedGetSensor;
import hubitat.zwave.commands.sensorbinaryv2.SensorBinarySupportedSensorReport;

import java.util.Map;

/** zwave.sensorBinaryV2: the commands of Z-Wave command class sensorbinaryv2, eg: zwave.sensorBinaryV2.sensorBinaryGet() */
public abstract class SensorBinaryV2 {
    public abstract SensorBinaryGet sensorBinaryGet();

    public abstract SensorBinaryGet sensorBinaryGet(Map<String, Object> properties);

    public abstract SensorBinaryReport sensorBinaryReport();

    public abstract SensorBinaryReport sensorBinaryReport(Map<String, Object> properties);

    public abstract SensorBinarySupportedGetSensor sensorBinarySupportedGetSensor();

    public abstract SensorBinarySupportedGetSensor sensorBinarySupportedGetSensor(Map<String, Object> properties);

    public abstract SensorBinarySupportedSensorReport sensorBinarySupportedSensorReport();

    public abstract SensorBinarySupportedSensorReport sensorBinarySupportedSensorReport(Map<String, Object> properties);
}
