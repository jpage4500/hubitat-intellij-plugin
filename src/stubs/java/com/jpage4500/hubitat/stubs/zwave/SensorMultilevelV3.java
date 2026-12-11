package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.sensormultilevelv3.SensorMultilevelGet;
import hubitat.zwave.commands.sensormultilevelv3.SensorMultilevelReport;

import java.util.Map;

/** zwave.sensorMultilevelV3: the commands of Z-Wave command class sensormultilevelv3, eg: zwave.sensorMultilevelV3.sensorMultilevelGet() */
public abstract class SensorMultilevelV3 {
    public abstract SensorMultilevelGet sensorMultilevelGet();

    public abstract SensorMultilevelGet sensorMultilevelGet(Map<String, Object> properties);

    public abstract SensorMultilevelReport sensorMultilevelReport();

    public abstract SensorMultilevelReport sensorMultilevelReport(Map<String, Object> properties);
}
