package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.switchmultilevelv3.SwitchMultilevelGet;
import hubitat.zwave.commands.switchmultilevelv3.SwitchMultilevelReport;
import hubitat.zwave.commands.switchmultilevelv3.SwitchMultilevelSet;
import hubitat.zwave.commands.switchmultilevelv3.SwitchMultilevelStartLevelChange;
import hubitat.zwave.commands.switchmultilevelv3.SwitchMultilevelStopLevelChange;
import hubitat.zwave.commands.switchmultilevelv3.SwitchMultilevelSupportedGet;
import hubitat.zwave.commands.switchmultilevelv3.SwitchMultilevelSupportedReport;

import java.util.Map;

/** zwave.switchMultilevelV3: the commands of Z-Wave command class switchmultilevelv3, eg: zwave.switchMultilevelV3.switchMultilevelGet() */
public abstract class SwitchMultilevelV3 {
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
