package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.switchmultilevelv1.SwitchMultilevelGet;
import hubitat.zwave.commands.switchmultilevelv1.SwitchMultilevelReport;
import hubitat.zwave.commands.switchmultilevelv1.SwitchMultilevelSet;
import hubitat.zwave.commands.switchmultilevelv1.SwitchMultilevelStartLevelChange;
import hubitat.zwave.commands.switchmultilevelv1.SwitchMultilevelStopLevelChange;

import java.util.Map;

/** zwave.switchMultilevelV1: the commands of Z-Wave command class switchmultilevelv1, eg: zwave.switchMultilevelV1.switchMultilevelGet() */
public abstract class SwitchMultilevelV1 {
    public abstract SwitchMultilevelGet switchMultilevelGet();

    public abstract SwitchMultilevelGet switchMultilevelGet(Map<String, Object> properties);

    public abstract SwitchMultilevelReport switchMultilevelReport();

    public abstract SwitchMultilevelReport switchMultilevelReport(Map<String, Object> properties);

    public abstract SwitchMultilevelSet switchMultilevelSet();

    public abstract SwitchMultilevelSet switchMultilevelSet(Map<String, Object> properties);

    public abstract SwitchMultilevelStartLevelChange switchMultilevelStartLevelChange();

    public abstract SwitchMultilevelStartLevelChange switchMultilevelStartLevelChange(Map<String, Object> properties);

    public abstract SwitchMultilevelStopLevelChange switchMultilevelStopLevelChange();

    public abstract SwitchMultilevelStopLevelChange switchMultilevelStopLevelChange(Map<String, Object> properties);
}
