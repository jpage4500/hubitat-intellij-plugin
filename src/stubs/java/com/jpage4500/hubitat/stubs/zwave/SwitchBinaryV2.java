package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.switchbinaryv2.SwitchBinaryGet;
import hubitat.zwave.commands.switchbinaryv2.SwitchBinaryReport;
import hubitat.zwave.commands.switchbinaryv2.SwitchBinarySet;

import java.util.Map;

/** zwave.switchBinaryV2: the commands of Z-Wave command class switchbinaryv2, eg: zwave.switchBinaryV2.switchBinaryGet() */
public abstract class SwitchBinaryV2 {
    public abstract SwitchBinaryGet switchBinaryGet();

    public abstract SwitchBinaryGet switchBinaryGet(Map<String, Object> properties);

    public abstract SwitchBinaryReport switchBinaryReport();

    public abstract SwitchBinaryReport switchBinaryReport(Map<String, Object> properties);

    public abstract SwitchBinarySet switchBinarySet();

    public abstract SwitchBinarySet switchBinarySet(Map<String, Object> properties);
}
