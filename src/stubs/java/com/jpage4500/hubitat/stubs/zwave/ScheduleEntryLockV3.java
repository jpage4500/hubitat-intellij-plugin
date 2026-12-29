package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.scheduleentrylockv3.ScheduleEntryLockDailyRepeatingGet;
import hubitat.zwave.commands.scheduleentrylockv3.ScheduleEntryLockDailyRepeatingReport;
import hubitat.zwave.commands.scheduleentrylockv3.ScheduleEntryLockDailyRepeatingSet;
import hubitat.zwave.commands.scheduleentrylockv3.ScheduleEntryLockEnableAllSet;
import hubitat.zwave.commands.scheduleentrylockv3.ScheduleEntryLockEnableSet;
import hubitat.zwave.commands.scheduleentrylockv3.ScheduleEntryLockTimeOffsetGet;
import hubitat.zwave.commands.scheduleentrylockv3.ScheduleEntryLockTimeOffsetReport;
import hubitat.zwave.commands.scheduleentrylockv3.ScheduleEntryLockTimeOffsetSet;
import hubitat.zwave.commands.scheduleentrylockv3.ScheduleEntryLockWeekDayGet;
import hubitat.zwave.commands.scheduleentrylockv3.ScheduleEntryLockWeekDayReport;
import hubitat.zwave.commands.scheduleentrylockv3.ScheduleEntryLockWeekDaySet;
import hubitat.zwave.commands.scheduleentrylockv3.ScheduleEntryLockYearDayGet;
import hubitat.zwave.commands.scheduleentrylockv3.ScheduleEntryLockYearDayReport;
import hubitat.zwave.commands.scheduleentrylockv3.ScheduleEntryLockYearDaySet;
import hubitat.zwave.commands.scheduleentrylockv3.ScheduleEntryTypeSupportedGet;
import hubitat.zwave.commands.scheduleentrylockv3.ScheduleEntryTypeSupportedReport;

import java.util.Map;

/** zwave.scheduleEntryLockV3: the commands of Z-Wave command class scheduleentrylockv3, eg: zwave.scheduleEntryLockV3.scheduleEntryLockDailyRepeatingGet() */
public abstract class ScheduleEntryLockV3 {
    public abstract ScheduleEntryLockDailyRepeatingGet scheduleEntryLockDailyRepeatingGet();

    public abstract ScheduleEntryLockDailyRepeatingGet scheduleEntryLockDailyRepeatingGet(Map<String, Object> properties);

    public abstract ScheduleEntryLockDailyRepeatingReport scheduleEntryLockDailyRepeatingReport();

    public abstract ScheduleEntryLockDailyRepeatingReport scheduleEntryLockDailyRepeatingReport(Map<String, Object> properties);

    public abstract ScheduleEntryLockDailyRepeatingSet scheduleEntryLockDailyRepeatingSet();

    public abstract ScheduleEntryLockDailyRepeatingSet scheduleEntryLockDailyRepeatingSet(Map<String, Object> properties);

    public abstract ScheduleEntryLockEnableAllSet scheduleEntryLockEnableAllSet();

    public abstract ScheduleEntryLockEnableAllSet scheduleEntryLockEnableAllSet(Map<String, Object> properties);

    public abstract ScheduleEntryLockEnableSet scheduleEntryLockEnableSet();

    public abstract ScheduleEntryLockEnableSet scheduleEntryLockEnableSet(Map<String, Object> properties);

    public abstract ScheduleEntryLockTimeOffsetGet scheduleEntryLockTimeOffsetGet();

    public abstract ScheduleEntryLockTimeOffsetGet scheduleEntryLockTimeOffsetGet(Map<String, Object> properties);

    public abstract ScheduleEntryLockTimeOffsetReport scheduleEntryLockTimeOffsetReport();

    public abstract ScheduleEntryLockTimeOffsetReport scheduleEntryLockTimeOffsetReport(Map<String, Object> properties);

    public abstract ScheduleEntryLockTimeOffsetSet scheduleEntryLockTimeOffsetSet();

    public abstract ScheduleEntryLockTimeOffsetSet scheduleEntryLockTimeOffsetSet(Map<String, Object> properties);

    public abstract ScheduleEntryLockWeekDayGet scheduleEntryLockWeekDayGet();

    public abstract ScheduleEntryLockWeekDayGet scheduleEntryLockWeekDayGet(Map<String, Object> properties);

    public abstract ScheduleEntryLockWeekDayReport scheduleEntryLockWeekDayReport();

    public abstract ScheduleEntryLockWeekDayReport scheduleEntryLockWeekDayReport(Map<String, Object> properties);

    public abstract ScheduleEntryLockWeekDaySet scheduleEntryLockWeekDaySet();

    public abstract ScheduleEntryLockWeekDaySet scheduleEntryLockWeekDaySet(Map<String, Object> properties);

    public abstract ScheduleEntryLockYearDayGet scheduleEntryLockYearDayGet();

    public abstract ScheduleEntryLockYearDayGet scheduleEntryLockYearDayGet(Map<String, Object> properties);

    public abstract ScheduleEntryLockYearDayReport scheduleEntryLockYearDayReport();

    public abstract ScheduleEntryLockYearDayReport scheduleEntryLockYearDayReport(Map<String, Object> properties);

    public abstract ScheduleEntryLockYearDaySet scheduleEntryLockYearDaySet();

    public abstract ScheduleEntryLockYearDaySet scheduleEntryLockYearDaySet(Map<String, Object> properties);

    public abstract ScheduleEntryTypeSupportedGet scheduleEntryTypeSupportedGet();

    public abstract ScheduleEntryTypeSupportedGet scheduleEntryTypeSupportedGet(Map<String, Object> properties);

    public abstract ScheduleEntryTypeSupportedReport scheduleEntryTypeSupportedReport();

    public abstract ScheduleEntryTypeSupportedReport scheduleEntryTypeSupportedReport(Map<String, Object> properties);
}
