package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.sensormultilevelv9.SensorMultilevelGet;
import hubitat.zwave.commands.sensormultilevelv9.SensorMultilevelReport;
import hubitat.zwave.commands.sensormultilevelv9.SensorMultilevelSupportedGetScale;
import hubitat.zwave.commands.sensormultilevelv9.SensorMultilevelSupportedGetSensor;
import hubitat.zwave.commands.sensormultilevelv9.SensorMultilevelSupportedScaleReport;
import hubitat.zwave.commands.sensormultilevelv9.SensorMultilevelSupportedSensorReport;

import java.util.Map;

/** zwave.sensorMultilevelV9: the commands of Z-Wave command class sensormultilevelv9, eg: zwave.sensorMultilevelV9.sensorMultilevelGet() */
public abstract class SensorMultilevelV9 {
    public abstract SensorMultilevelGet sensorMultilevelGet();

    public abstract SensorMultilevelGet sensorMultilevelGet(Map<String, Object> properties);

    public abstract SensorMultilevelReport sensorMultilevelReport();

    public abstract SensorMultilevelReport sensorMultilevelReport(Map<String, Object> properties);

    public abstract SensorMultilevelSupportedGetScale sensorMultilevelSupportedGetScale();

    public abstract SensorMultilevelSupportedGetScale sensorMultilevelSupportedGetScale(Map<String, Object> properties);

    public abstract SensorMultilevelSupportedGetSensor sensorMultilevelSupportedGetSensor();

    public abstract SensorMultilevelSupportedGetSensor sensorMultilevelSupportedGetSensor(Map<String, Object> properties);

    public abstract SensorMultilevelSupportedScaleReport sensorMultilevelSupportedScaleReport();

    public abstract SensorMultilevelSupportedScaleReport sensorMultilevelSupportedScaleReport(Map<String, Object> properties);

    public abstract SensorMultilevelSupportedSensorReport sensorMultilevelSupportedSensorReport();

    public abstract SensorMultilevelSupportedSensorReport sensorMultilevelSupportedSensorReport(Map<String, Object> properties);
}
