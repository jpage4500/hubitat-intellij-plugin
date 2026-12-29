package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.switchmultilevelv2.SwitchMultilevelGet;
import hubitat.zwave.commands.switchmultilevelv2.SwitchMultilevelReport;
import hubitat.zwave.commands.switchmultilevelv2.SwitchMultilevelSet;
import hubitat.zwave.commands.switchmultilevelv2.SwitchMultilevelStartLevelChange;
import hubitat.zwave.commands.switchmultilevelv2.SwitchMultilevelStopLevelChange;

import java.util.Map;

/** zwave.switchMultilevelV2: the commands of Z-Wave command class switchmultilevelv2, eg: zwave.switchMultilevelV2.switchMultilevelGet() */
public abstract class SwitchMultilevelV2 {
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
