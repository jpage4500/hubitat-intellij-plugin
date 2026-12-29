package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.basicwindowcoveringv1.BasicWindowCoveringStartLevelChange;
import hubitat.zwave.commands.basicwindowcoveringv1.BasicWindowCoveringStopLevelChange;

import java.util.Map;

/** zwave.basicWindowCoveringV1: the commands of Z-Wave command class basicwindowcoveringv1, eg: zwave.basicWindowCoveringV1.basicWindowCoveringStartLevelChange() */
public abstract class BasicWindowCoveringV1 {
    public abstract BasicWindowCoveringStartLevelChange basicWindowCoveringStartLevelChange();

    public abstract BasicWindowCoveringStartLevelChange basicWindowCoveringStartLevelChange(Map<String, Object> properties);

    public abstract BasicWindowCoveringStopLevelChange basicWindowCoveringStopLevelChange();

    public abstract BasicWindowCoveringStopLevelChange basicWindowCoveringStopLevelChange(Map<String, Object> properties);
}
