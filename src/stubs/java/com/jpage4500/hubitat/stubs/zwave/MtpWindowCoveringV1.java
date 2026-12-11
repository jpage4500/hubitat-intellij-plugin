package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.mtpwindowcoveringv1.MoveToPositionGet;
import hubitat.zwave.commands.mtpwindowcoveringv1.MoveToPositionReport;
import hubitat.zwave.commands.mtpwindowcoveringv1.MoveToPositionSet;

import java.util.Map;

/** zwave.mtpWindowCoveringV1: the commands of Z-Wave command class mtpwindowcoveringv1, eg: zwave.mtpWindowCoveringV1.moveToPositionGet() */
public abstract class MtpWindowCoveringV1 {
    public abstract MoveToPositionGet moveToPositionGet();

    public abstract MoveToPositionGet moveToPositionGet(Map<String, Object> properties);

    public abstract MoveToPositionReport moveToPositionReport();

    public abstract MoveToPositionReport moveToPositionReport(Map<String, Object> properties);

    public abstract MoveToPositionSet moveToPositionSet();

    public abstract MoveToPositionSet moveToPositionSet(Map<String, Object> properties);
}
