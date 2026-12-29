package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.sensormultilevelv1.SensorMultilevelGet;
import hubitat.zwave.commands.sensormultilevelv1.SensorMultilevelReport;

import java.util.Map;

/** zwave.sensorMultilevelV1: the commands of Z-Wave command class sensormultilevelv1, eg: zwave.sensorMultilevelV1.sensorMultilevelGet() */
public abstract class SensorMultilevelV1 {
    public abstract SensorMultilevelGet sensorMultilevelGet();

    public abstract SensorMultilevelGet sensorMultilevelGet(Map<String, Object> properties);

    public abstract SensorMultilevelReport sensorMultilevelReport();

    public abstract SensorMultilevelReport sensorMultilevelReport(Map<String, Object> properties);
}
