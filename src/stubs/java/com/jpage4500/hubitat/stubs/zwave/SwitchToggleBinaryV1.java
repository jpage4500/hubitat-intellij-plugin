package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.switchtogglebinaryv1.SwitchToggleBinaryGet;
import hubitat.zwave.commands.switchtogglebinaryv1.SwitchToggleBinaryReport;
import hubitat.zwave.commands.switchtogglebinaryv1.SwitchToggleBinarySet;

import java.util.Map;

/** zwave.switchToggleBinaryV1: the commands of Z-Wave command class switchtogglebinaryv1, eg: zwave.switchToggleBinaryV1.switchToggleBinaryGet() */
public abstract class SwitchToggleBinaryV1 {
    public abstract SwitchToggleBinaryGet switchToggleBinaryGet();

    public abstract SwitchToggleBinaryGet switchToggleBinaryGet(Map<String, Object> properties);

    public abstract SwitchToggleBinaryReport switchToggleBinaryReport();

    public abstract SwitchToggleBinaryReport switchToggleBinaryReport(Map<String, Object> properties);

    public abstract SwitchToggleBinarySet switchToggleBinarySet();

    public abstract SwitchToggleBinarySet switchToggleBinarySet(Map<String, Object> properties);
}
