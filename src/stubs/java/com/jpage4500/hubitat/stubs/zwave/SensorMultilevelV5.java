package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.sensormultilevelv5.SensorMultilevelGet;
import hubitat.zwave.commands.sensormultilevelv5.SensorMultilevelReport;
import hubitat.zwave.commands.sensormultilevelv5.SensorMultilevelSupportedGetScale;
import hubitat.zwave.commands.sensormultilevelv5.SensorMultilevelSupportedGetSensor;
import hubitat.zwave.commands.sensormultilevelv5.SensorMultilevelSupportedScaleReport;
import hubitat.zwave.commands.sensormultilevelv5.SensorMultilevelSupportedSensorReport;

import java.util.Map;

/** zwave.sensorMultilevelV5: the commands of Z-Wave command class sensormultilevelv5, eg: zwave.sensorMultilevelV5.sensorMultilevelGet() */
public abstract class SensorMultilevelV5 {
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
