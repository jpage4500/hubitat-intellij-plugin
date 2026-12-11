package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.alarmv1.AlarmGet;
import hubitat.zwave.commands.alarmv1.AlarmReport;

import java.util.Map;

/** zwave.alarmV1: the commands of Z-Wave command class alarmv1, eg: zwave.alarmV1.alarmGet() */
public abstract class AlarmV1 {
    public abstract AlarmGet alarmGet();

    public abstract AlarmGet alarmGet(Map<String, Object> properties);

    public abstract AlarmReport alarmReport();

    public abstract AlarmReport alarmReport(Map<String, Object> properties);
}
