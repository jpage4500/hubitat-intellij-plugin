package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.sensorconfigurationv1.SensorTriggerLevelGet;
import hubitat.zwave.commands.sensorconfigurationv1.SensorTriggerLevelReport;
import hubitat.zwave.commands.sensorconfigurationv1.SensorTriggerLevelSet;

import java.util.Map;

/** zwave.sensorConfigurationV1: the commands of Z-Wave command class sensorconfigurationv1, eg: zwave.sensorConfigurationV1.sensorTriggerLevelGet() */
public abstract class SensorConfigurationV1 {
    public abstract SensorTriggerLevelGet sensorTriggerLevelGet();

    public abstract SensorTriggerLevelGet sensorTriggerLevelGet(Map<String, Object> properties);

    public abstract SensorTriggerLevelReport sensorTriggerLevelReport();

    public abstract SensorTriggerLevelReport sensorTriggerLevelReport(Map<String, Object> properties);

    public abstract SensorTriggerLevelSet sensorTriggerLevelSet();

    public abstract SensorTriggerLevelSet sensorTriggerLevelSet(Map<String, Object> properties);
}
