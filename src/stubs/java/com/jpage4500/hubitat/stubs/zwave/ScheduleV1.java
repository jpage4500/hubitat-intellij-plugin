package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.schedulev1.CommandScheduleGet;
import hubitat.zwave.commands.schedulev1.CommandScheduleReport;
import hubitat.zwave.commands.schedulev1.CommandScheduleSet;
import hubitat.zwave.commands.schedulev1.ScheduleRemove;
import hubitat.zwave.commands.schedulev1.ScheduleStateGet;
import hubitat.zwave.commands.schedulev1.ScheduleStateReport;
import hubitat.zwave.commands.schedulev1.ScheduleStateSet;
import hubitat.zwave.commands.schedulev1.ScheduleSupportedGet;
import hubitat.zwave.commands.schedulev1.ScheduleSupportedReport;

import java.util.Map;

/** zwave.scheduleV1: the commands of Z-Wave command class schedulev1, eg: zwave.scheduleV1.commandScheduleGet() */
public abstract class ScheduleV1 {
    public abstract CommandScheduleGet commandScheduleGet();

    public abstract CommandScheduleGet commandScheduleGet(Map<String, Object> properties);

    public abstract CommandScheduleReport commandScheduleReport();

    public abstract CommandScheduleReport commandScheduleReport(Map<String, Object> properties);

    public abstract CommandScheduleSet commandScheduleSet();

    public abstract CommandScheduleSet commandScheduleSet(Map<String, Object> properties);

    public abstract ScheduleRemove scheduleRemove();

    public abstract ScheduleRemove scheduleRemove(Map<String, Object> properties);

    public abstract ScheduleStateGet scheduleStateGet();

    public abstract ScheduleStateGet scheduleStateGet(Map<String, Object> properties);

    public abstract ScheduleStateReport scheduleStateReport();

    public abstract ScheduleStateReport scheduleStateReport(Map<String, Object> properties);

    public abstract ScheduleStateSet scheduleStateSet();

    public abstract ScheduleStateSet scheduleStateSet(Map<String, Object> properties);

    public abstract ScheduleSupportedGet scheduleSupportedGet();

    public abstract ScheduleSupportedGet scheduleSupportedGet(Map<String, Object> properties);

    public abstract ScheduleSupportedReport scheduleSupportedReport();

    public abstract ScheduleSupportedReport scheduleSupportedReport(Map<String, Object> properties);
}
