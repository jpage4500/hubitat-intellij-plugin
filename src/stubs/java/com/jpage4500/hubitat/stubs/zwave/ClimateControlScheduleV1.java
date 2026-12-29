package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.climatecontrolschedulev1.ScheduleChangedGet;
import hubitat.zwave.commands.climatecontrolschedulev1.ScheduleChangedReport;
import hubitat.zwave.commands.climatecontrolschedulev1.ScheduleGet;
import hubitat.zwave.commands.climatecontrolschedulev1.ScheduleOverrideGet;
import hubitat.zwave.commands.climatecontrolschedulev1.ScheduleOverrideReport;
import hubitat.zwave.commands.climatecontrolschedulev1.ScheduleOverrideSet;
import hubitat.zwave.commands.climatecontrolschedulev1.ScheduleReport;
import hubitat.zwave.commands.climatecontrolschedulev1.ScheduleSet;

import java.util.Map;

/** zwave.climateControlScheduleV1: the commands of Z-Wave command class climatecontrolschedulev1, eg: zwave.climateControlScheduleV1.scheduleChangedGet() */
public abstract class ClimateControlScheduleV1 {
    public abstract ScheduleChangedGet scheduleChangedGet();

    public abstract ScheduleChangedGet scheduleChangedGet(Map<String, Object> properties);

    public abstract ScheduleChangedReport scheduleChangedReport();

    public abstract ScheduleChangedReport scheduleChangedReport(Map<String, Object> properties);

    public abstract ScheduleGet scheduleGet();

    public abstract ScheduleGet scheduleGet(Map<String, Object> properties);

    public abstract ScheduleOverrideGet scheduleOverrideGet();

    public abstract ScheduleOverrideGet scheduleOverrideGet(Map<String, Object> properties);

    public abstract ScheduleOverrideReport scheduleOverrideReport();

    public abstract ScheduleOverrideReport scheduleOverrideReport(Map<String, Object> properties);

    public abstract ScheduleOverrideSet scheduleOverrideSet();

    public abstract ScheduleOverrideSet scheduleOverrideSet(Map<String, Object> properties);

    public abstract ScheduleReport scheduleReport();

    public abstract ScheduleReport scheduleReport(Map<String, Object> properties);

    public abstract ScheduleSet scheduleSet();

    public abstract ScheduleSet scheduleSet(Map<String, Object> properties);
}
