package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.scheduleentrylockv1.ScheduleEntryLockEnableAllSet;
import hubitat.zwave.commands.scheduleentrylockv1.ScheduleEntryLockEnableSet;
import hubitat.zwave.commands.scheduleentrylockv1.ScheduleEntryLockWeekDayGet;
import hubitat.zwave.commands.scheduleentrylockv1.ScheduleEntryLockWeekDayReport;
import hubitat.zwave.commands.scheduleentrylockv1.ScheduleEntryLockWeekDaySet;
import hubitat.zwave.commands.scheduleentrylockv1.ScheduleEntryLockYearDayGet;
import hubitat.zwave.commands.scheduleentrylockv1.ScheduleEntryLockYearDayReport;
import hubitat.zwave.commands.scheduleentrylockv1.ScheduleEntryLockYearDaySet;
import hubitat.zwave.commands.scheduleentrylockv1.ScheduleEntryTypeSupportedGet;
import hubitat.zwave.commands.scheduleentrylockv1.ScheduleEntryTypeSupportedReport;

import java.util.Map;

/** zwave.scheduleEntryLockV1: the commands of Z-Wave command class scheduleentrylockv1, eg: zwave.scheduleEntryLockV1.scheduleEntryLockEnableAllSet() */
public abstract class ScheduleEntryLockV1 {
    public abstract ScheduleEntryLockEnableAllSet scheduleEntryLockEnableAllSet();

    public abstract ScheduleEntryLockEnableAllSet scheduleEntryLockEnableAllSet(Map<String, Object> properties);

    public abstract ScheduleEntryLockEnableSet scheduleEntryLockEnableSet();

    public abstract ScheduleEntryLockEnableSet scheduleEntryLockEnableSet(Map<String, Object> properties);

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
