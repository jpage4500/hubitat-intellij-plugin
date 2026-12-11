package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.sensoralarmv1.SensorAlarmGet;
import hubitat.zwave.commands.sensoralarmv1.SensorAlarmReport;
import hubitat.zwave.commands.sensoralarmv1.SensorAlarmSupportedGet;
import hubitat.zwave.commands.sensoralarmv1.SensorAlarmSupportedReport;

import java.util.Map;

/** zwave.sensorAlarmV1: the commands of Z-Wave command class sensoralarmv1, eg: zwave.sensorAlarmV1.sensorAlarmGet() */
public abstract class SensorAlarmV1 {
    public abstract SensorAlarmGet sensorAlarmGet();

    public abstract SensorAlarmGet sensorAlarmGet(Map<String, Object> properties);

    public abstract SensorAlarmReport sensorAlarmReport();

    public abstract SensorAlarmReport sensorAlarmReport(Map<String, Object> properties);

    public abstract SensorAlarmSupportedGet sensorAlarmSupportedGet();

    public abstract SensorAlarmSupportedGet sensorAlarmSupportedGet(Map<String, Object> properties);

    public abstract SensorAlarmSupportedReport sensorAlarmSupportedReport();

    public abstract SensorAlarmSupportedReport sensorAlarmSupportedReport(Map<String, Object> properties);
}
