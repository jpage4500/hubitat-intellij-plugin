package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.sensormultilevelv2.SensorMultilevelGet;
import hubitat.zwave.commands.sensormultilevelv2.SensorMultilevelReport;

import java.util.Map;

/** zwave.sensorMultilevelV2: the commands of Z-Wave command class sensormultilevelv2, eg: zwave.sensorMultilevelV2.sensorMultilevelGet() */
public abstract class SensorMultilevelV2 {
    public abstract SensorMultilevelGet sensorMultilevelGet();

    public abstract SensorMultilevelGet sensorMultilevelGet(Map<String, Object> properties);

    public abstract SensorMultilevelReport sensorMultilevelReport();

    public abstract SensorMultilevelReport sensorMultilevelReport(Map<String, Object> properties);
}
