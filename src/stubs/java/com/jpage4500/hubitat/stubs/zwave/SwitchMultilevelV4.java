package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.switchmultilevelv4.SwitchMultilevelGet;
import hubitat.zwave.commands.switchmultilevelv4.SwitchMultilevelReport;
import hubitat.zwave.commands.switchmultilevelv4.SwitchMultilevelSet;
import hubitat.zwave.commands.switchmultilevelv4.SwitchMultilevelStartLevelChange;
import hubitat.zwave.commands.switchmultilevelv4.SwitchMultilevelStopLevelChange;
import hubitat.zwave.commands.switchmultilevelv4.SwitchMultilevelSupportedGet;
import hubitat.zwave.commands.switchmultilevelv4.SwitchMultilevelSupportedReport;

import java.util.Map;

/** zwave.switchMultilevelV4: the commands of Z-Wave command class switchmultilevelv4, eg: zwave.switchMultilevelV4.switchMultilevelGet() */
public abstract class SwitchMultilevelV4 {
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

    public abstract SwitchMultilevelSupportedGet switchMultilevelSupportedGet();

    public abstract SwitchMultilevelSupportedGet switchMultilevelSupportedGet(Map<String, Object> properties);

    public abstract SwitchMultilevelSupportedReport switchMultilevelSupportedReport();

    public abstract SwitchMultilevelSupportedReport switchMultilevelSupportedReport(Map<String, Object> properties);
}
