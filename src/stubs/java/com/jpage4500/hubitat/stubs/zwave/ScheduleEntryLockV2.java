package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.scheduleentrylockv2.ScheduleEntryLockEnableAllSet;
import hubitat.zwave.commands.scheduleentrylockv2.ScheduleEntryLockEnableSet;
import hubitat.zwave.commands.scheduleentrylockv2.ScheduleEntryLockTimeOffsetGet;
import hubitat.zwave.commands.scheduleentrylockv2.ScheduleEntryLockTimeOffsetReport;
import hubitat.zwave.commands.scheduleentrylockv2.ScheduleEntryLockTimeOffsetSet;
import hubitat.zwave.commands.scheduleentrylockv2.ScheduleEntryLockWeekDayGet;
import hubitat.zwave.commands.scheduleentrylockv2.ScheduleEntryLockWeekDayReport;
import hubitat.zwave.commands.scheduleentrylockv2.ScheduleEntryLockWeekDaySet;
import hubitat.zwave.commands.scheduleentrylockv2.ScheduleEntryLockYearDayGet;
import hubitat.zwave.commands.scheduleentrylockv2.ScheduleEntryLockYearDayReport;
import hubitat.zwave.commands.scheduleentrylockv2.ScheduleEntryLockYearDaySet;
import hubitat.zwave.commands.scheduleentrylockv2.ScheduleEntryTypeSupportedGet;
import hubitat.zwave.commands.scheduleentrylockv2.ScheduleEntryTypeSupportedReport;

import java.util.Map;

/** zwave.scheduleEntryLockV2: the commands of Z-Wave command class scheduleentrylockv2, eg: zwave.scheduleEntryLockV2.scheduleEntryLockEnableAllSet() */
public abstract class ScheduleEntryLockV2 {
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
