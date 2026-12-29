package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.switchbinaryv1.SwitchBinaryGet;
import hubitat.zwave.commands.switchbinaryv1.SwitchBinaryReport;
import hubitat.zwave.commands.switchbinaryv1.SwitchBinarySet;

import java.util.Map;

/** zwave.switchBinaryV1: the commands of Z-Wave command class switchbinaryv1, eg: zwave.switchBinaryV1.switchBinaryGet() */
public abstract class SwitchBinaryV1 {
    public abstract SwitchBinaryGet switchBinaryGet();

    public abstract SwitchBinaryGet switchBinaryGet(Map<String, Object> properties);

    public abstract SwitchBinaryReport switchBinaryReport();

    public abstract SwitchBinaryReport switchBinaryReport(Map<String, Object> properties);

    public abstract SwitchBinarySet switchBinarySet();

    public abstract SwitchBinarySet switchBinarySet(Map<String, Object> properties);
}
