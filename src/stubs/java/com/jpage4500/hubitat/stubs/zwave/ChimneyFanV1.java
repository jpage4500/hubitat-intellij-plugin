package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.chimneyfanv1.ChimneyFanAlarmLogGet;
import hubitat.zwave.commands.chimneyfanv1.ChimneyFanAlarmLogReport;
import hubitat.zwave.commands.chimneyfanv1.ChimneyFanAlarmLogSet;
import hubitat.zwave.commands.chimneyfanv1.ChimneyFanAlarmStatusGet;
import hubitat.zwave.commands.chimneyfanv1.ChimneyFanAlarmStatusReport;
import hubitat.zwave.commands.chimneyfanv1.ChimneyFanAlarmStatusSet;
import hubitat.zwave.commands.chimneyfanv1.ChimneyFanAlarmTempGet;
import hubitat.zwave.commands.chimneyfanv1.ChimneyFanAlarmTempReport;
import hubitat.zwave.commands.chimneyfanv1.ChimneyFanAlarmTempSet;
import hubitat.zwave.commands.chimneyfanv1.ChimneyFanBoostTimeGet;
import hubitat.zwave.commands.chimneyfanv1.ChimneyFanBoostTimeReport;
import hubitat.zwave.commands.chimneyfanv1.ChimneyFanBoostTimeSet;
import hubitat.zwave.commands.chimneyfanv1.ChimneyFanDefaultSet;
import hubitat.zwave.commands.chimneyfanv1.ChimneyFanMinSpeedGet;
import hubitat.zwave.commands.chimneyfanv1.ChimneyFanMinSpeedReport;
import hubitat.zwave.commands.chimneyfanv1.ChimneyFanMinSpeedSet;
import hubitat.zwave.commands.chimneyfanv1.ChimneyFanModeGet;
import hubitat.zwave.commands.chimneyfanv1.ChimneyFanModeReport;
import hubitat.zwave.commands.chimneyfanv1.ChimneyFanModeSet;
import hubitat.zwave.commands.chimneyfanv1.ChimneyFanSetupGet;
import hubitat.zwave.commands.chimneyfanv1.ChimneyFanSetupReport;
import hubitat.zwave.commands.chimneyfanv1.ChimneyFanSetupSet;
import hubitat.zwave.commands.chimneyfanv1.ChimneyFanSpeedGet;
import hubitat.zwave.commands.chimneyfanv1.ChimneyFanSpeedReport;
import hubitat.zwave.commands.chimneyfanv1.ChimneyFanSpeedSet;
import hubitat.zwave.commands.chimneyfanv1.ChimneyFanStartTempGet;
import hubitat.zwave.commands.chimneyfanv1.ChimneyFanStartTempReport;
import hubitat.zwave.commands.chimneyfanv1.ChimneyFanStartTempSet;
import hubitat.zwave.commands.chimneyfanv1.ChimneyFanStateGet;
import hubitat.zwave.commands.chimneyfanv1.ChimneyFanStateReport;
import hubitat.zwave.commands.chimneyfanv1.ChimneyFanStateSet;
import hubitat.zwave.commands.chimneyfanv1.ChimneyFanStatusGet;
import hubitat.zwave.commands.chimneyfanv1.ChimneyFanStatusReport;
import hubitat.zwave.commands.chimneyfanv1.ChimneyFanStopTempGet;
import hubitat.zwave.commands.chimneyfanv1.ChimneyFanStopTempReport;
import hubitat.zwave.commands.chimneyfanv1.ChimneyFanStopTempSet;
import hubitat.zwave.commands.chimneyfanv1.ChimneyFanStopTimeGet;
import hubitat.zwave.commands.chimneyfanv1.ChimneyFanStopTimeReport;
import hubitat.zwave.commands.chimneyfanv1.ChimneyFanStopTimeSet;

import java.util.Map;

/** zwave.chimneyFanV1: the commands of Z-Wave command class chimneyfanv1, eg: zwave.chimneyFanV1.chimneyFanAlarmLogGet() */
public abstract class ChimneyFanV1 {
    public abstract ChimneyFanAlarmLogGet chimneyFanAlarmLogGet();

    public abstract ChimneyFanAlarmLogGet chimneyFanAlarmLogGet(Map<String, Object> properties);

    public abstract ChimneyFanAlarmLogReport chimneyFanAlarmLogReport();

    public abstract ChimneyFanAlarmLogReport chimneyFanAlarmLogReport(Map<String, Object> properties);

    public abstract ChimneyFanAlarmLogSet chimneyFanAlarmLogSet();

    public abstract ChimneyFanAlarmLogSet chimneyFanAlarmLogSet(Map<String, Object> properties);

    public abstract ChimneyFanAlarmStatusGet chimneyFanAlarmStatusGet();

    public abstract ChimneyFanAlarmStatusGet chimneyFanAlarmStatusGet(Map<String, Object> properties);

    public abstract ChimneyFanAlarmStatusReport chimneyFanAlarmStatusReport();

    public abstract ChimneyFanAlarmStatusReport chimneyFanAlarmStatusReport(Map<String, Object> properties);

    public abstract ChimneyFanAlarmStatusSet chimneyFanAlarmStatusSet();

    public abstract ChimneyFanAlarmStatusSet chimneyFanAlarmStatusSet(Map<String, Object> properties);

    public abstract ChimneyFanAlarmTempGet chimneyFanAlarmTempGet();

    public abstract ChimneyFanAlarmTempGet chimneyFanAlarmTempGet(Map<String, Object> properties);

    public abstract ChimneyFanAlarmTempReport chimneyFanAlarmTempReport();

    public abstract ChimneyFanAlarmTempReport chimneyFanAlarmTempReport(Map<String, Object> properties);

    public abstract ChimneyFanAlarmTempSet chimneyFanAlarmTempSet();

    public abstract ChimneyFanAlarmTempSet chimneyFanAlarmTempSet(Map<String, Object> properties);

    public abstract ChimneyFanBoostTimeGet chimneyFanBoostTimeGet();

    public abstract ChimneyFanBoostTimeGet chimneyFanBoostTimeGet(Map<String, Object> properties);

    public abstract ChimneyFanBoostTimeReport chimneyFanBoostTimeReport();

    public abstract ChimneyFanBoostTimeReport chimneyFanBoostTimeReport(Map<String, Object> properties);

    public abstract ChimneyFanBoostTimeSet chimneyFanBoostTimeSet();

    public abstract ChimneyFanBoostTimeSet chimneyFanBoostTimeSet(Map<String, Object> properties);

    public abstract ChimneyFanDefaultSet chimneyFanDefaultSet();

    public abstract ChimneyFanDefaultSet chimneyFanDefaultSet(Map<String, Object> properties);

    public abstract ChimneyFanMinSpeedGet chimneyFanMinSpeedGet();

    public abstract ChimneyFanMinSpeedGet chimneyFanMinSpeedGet(Map<String, Object> properties);

    public abstract ChimneyFanMinSpeedReport chimneyFanMinSpeedReport();

    public abstract ChimneyFanMinSpeedReport chimneyFanMinSpeedReport(Map<String, Object> properties);

    public abstract ChimneyFanMinSpeedSet chimneyFanMinSpeedSet();

    public abstract ChimneyFanMinSpeedSet chimneyFanMinSpeedSet(Map<String, Object> properties);

    public abstract ChimneyFanModeGet chimneyFanModeGet();

    public abstract ChimneyFanModeGet chimneyFanModeGet(Map<String, Object> properties);

    public abstract ChimneyFanModeReport chimneyFanModeReport();

    public abstract ChimneyFanModeReport chimneyFanModeReport(Map<String, Object> properties);

    public abstract ChimneyFanModeSet chimneyFanModeSet();

    public abstract ChimneyFanModeSet chimneyFanModeSet(Map<String, Object> properties);

    public abstract ChimneyFanSetupGet chimneyFanSetupGet();

    public abstract ChimneyFanSetupGet chimneyFanSetupGet(Map<String, Object> properties);

    public abstract ChimneyFanSetupReport chimneyFanSetupReport();

    public abstract ChimneyFanSetupReport chimneyFanSetupReport(Map<String, Object> properties);

    public abstract ChimneyFanSetupSet chimneyFanSetupSet();

    public abstract ChimneyFanSetupSet chimneyFanSetupSet(Map<String, Object> properties);

    public abstract ChimneyFanSpeedGet chimneyFanSpeedGet();

    public abstract ChimneyFanSpeedGet chimneyFanSpeedGet(Map<String, Object> properties);

    public abstract ChimneyFanSpeedReport chimneyFanSpeedReport();

    public abstract ChimneyFanSpeedReport chimneyFanSpeedReport(Map<String, Object> properties);

    public abstract ChimneyFanSpeedSet chimneyFanSpeedSet();

    public abstract ChimneyFanSpeedSet chimneyFanSpeedSet(Map<String, Object> properties);

    public abstract ChimneyFanStartTempGet chimneyFanStartTempGet();

    public abstract ChimneyFanStartTempGet chimneyFanStartTempGet(Map<String, Object> properties);

    public abstract ChimneyFanStartTempReport chimneyFanStartTempReport();

    public abstract ChimneyFanStartTempReport chimneyFanStartTempReport(Map<String, Object> properties);

    public abstract ChimneyFanStartTempSet chimneyFanStartTempSet();

    public abstract ChimneyFanStartTempSet chimneyFanStartTempSet(Map<String, Object> properties);

    public abstract ChimneyFanStateGet chimneyFanStateGet();

    public abstract ChimneyFanStateGet chimneyFanStateGet(Map<String, Object> properties);

    public abstract ChimneyFanStateReport chimneyFanStateReport();

    public abstract ChimneyFanStateReport chimneyFanStateReport(Map<String, Object> properties);

    public abstract ChimneyFanStateSet chimneyFanStateSet();

    public abstract ChimneyFanStateSet chimneyFanStateSet(Map<String, Object> properties);

    public abstract ChimneyFanStatusGet chimneyFanStatusGet();

    public abstract ChimneyFanStatusGet chimneyFanStatusGet(Map<String, Object> properties);

    public abstract ChimneyFanStatusReport chimneyFanStatusReport();

    public abstract ChimneyFanStatusReport chimneyFanStatusReport(Map<String, Object> properties);

    public abstract ChimneyFanStopTempGet chimneyFanStopTempGet();

    public abstract ChimneyFanStopTempGet chimneyFanStopTempGet(Map<String, Object> properties);

    public abstract ChimneyFanStopTempReport chimneyFanStopTempReport();

    public abstract ChimneyFanStopTempReport chimneyFanStopTempReport(Map<String, Object> properties);

    public abstract ChimneyFanStopTempSet chimneyFanStopTempSet();

    public abstract ChimneyFanStopTempSet chimneyFanStopTempSet(Map<String, Object> properties);

    public abstract ChimneyFanStopTimeGet chimneyFanStopTimeGet();

    public abstract ChimneyFanStopTimeGet chimneyFanStopTimeGet(Map<String, Object> properties);

    public abstract ChimneyFanStopTimeReport chimneyFanStopTimeReport();

    public abstract ChimneyFanStopTimeReport chimneyFanStopTimeReport(Map<String, Object> properties);

    public abstract ChimneyFanStopTimeSet chimneyFanStopTimeSet();

    public abstract ChimneyFanStopTimeSet chimneyFanStopTimeSet(Map<String, Object> properties);
}
