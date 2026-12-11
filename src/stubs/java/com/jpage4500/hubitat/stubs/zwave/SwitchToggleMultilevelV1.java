package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.switchtogglemultilevelv1.SwitchToggleMultilevelGet;
import hubitat.zwave.commands.switchtogglemultilevelv1.SwitchToggleMultilevelReport;
import hubitat.zwave.commands.switchtogglemultilevelv1.SwitchToggleMultilevelSet;
import hubitat.zwave.commands.switchtogglemultilevelv1.SwitchToggleMultilevelStartLevelChange;
import hubitat.zwave.commands.switchtogglemultilevelv1.SwitchToggleMultilevelStopLevelChange;

import java.util.Map;

/** zwave.switchToggleMultilevelV1: the commands of Z-Wave command class switchtogglemultilevelv1, eg: zwave.switchToggleMultilevelV1.switchToggleMultilevelGet() */
public abstract class SwitchToggleMultilevelV1 {
    public abstract SwitchToggleMultilevelGet switchToggleMultilevelGet();

    public abstract SwitchToggleMultilevelGet switchToggleMultilevelGet(Map<String, Object> properties);

    public abstract SwitchToggleMultilevelReport switchToggleMultilevelReport();

    public abstract SwitchToggleMultilevelReport switchToggleMultilevelReport(Map<String, Object> properties);

    public abstract SwitchToggleMultilevelSet switchToggleMultilevelSet();

    public abstract SwitchToggleMultilevelSet switchToggleMultilevelSet(Map<String, Object> properties);

    public abstract SwitchToggleMultilevelStartLevelChange switchToggleMultilevelStartLevelChange();

    public abstract SwitchToggleMultilevelStartLevelChange switchToggleMultilevelStartLevelChange(Map<String, Object> properties);

    public abstract SwitchToggleMultilevelStopLevelChange switchToggleMultilevelStopLevelChange();

    public abstract SwitchToggleMultilevelStopLevelChange switchToggleMultilevelStopLevelChange(Map<String, Object> properties);
}
