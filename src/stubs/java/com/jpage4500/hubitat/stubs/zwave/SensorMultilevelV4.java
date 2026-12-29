package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.sensormultilevelv4.SensorMultilevelGet;
import hubitat.zwave.commands.sensormultilevelv4.SensorMultilevelReport;

import java.util.Map;

/** zwave.sensorMultilevelV4: the commands of Z-Wave command class sensormultilevelv4, eg: zwave.sensorMultilevelV4.sensorMultilevelGet() */
public abstract class SensorMultilevelV4 {
    public abstract SensorMultilevelGet sensorMultilevelGet();

    public abstract SensorMultilevelGet sensorMultilevelGet(Map<String, Object> properties);

    public abstract SensorMultilevelReport sensorMultilevelReport();

    public abstract SensorMultilevelReport sensorMultilevelReport(Map<String, Object> properties);
}
