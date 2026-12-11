package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.alarmv2.AlarmGet;
import hubitat.zwave.commands.alarmv2.AlarmReport;
import hubitat.zwave.commands.alarmv2.AlarmSet;
import hubitat.zwave.commands.alarmv2.AlarmTypeSupportedGet;
import hubitat.zwave.commands.alarmv2.AlarmTypeSupportedReport;

import java.util.Map;

/** zwave.alarmV2: the commands of Z-Wave command class alarmv2, eg: zwave.alarmV2.alarmGet() */
public abstract class AlarmV2 {
    public abstract AlarmGet alarmGet();

    public abstract AlarmGet alarmGet(Map<String, Object> properties);

    public abstract AlarmReport alarmReport();

    public abstract AlarmReport alarmReport(Map<String, Object> properties);

    public abstract AlarmSet alarmSet();

    public abstract AlarmSet alarmSet(Map<String, Object> properties);

    public abstract AlarmTypeSupportedGet alarmTypeSupportedGet();

    public abstract AlarmTypeSupportedGet alarmTypeSupportedGet(Map<String, Object> properties);

    public abstract AlarmTypeSupportedReport alarmTypeSupportedReport();

    public abstract AlarmTypeSupportedReport alarmTypeSupportedReport(Map<String, Object> properties);
}
