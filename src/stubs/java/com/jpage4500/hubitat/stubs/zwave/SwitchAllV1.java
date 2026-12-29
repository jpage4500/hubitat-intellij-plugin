package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.switchallv1.SwitchAllGet;
import hubitat.zwave.commands.switchallv1.SwitchAllOff;
import hubitat.zwave.commands.switchallv1.SwitchAllOn;
import hubitat.zwave.commands.switchallv1.SwitchAllReport;
import hubitat.zwave.commands.switchallv1.SwitchAllSet;

import java.util.Map;

/** zwave.switchAllV1: the commands of Z-Wave command class switchallv1, eg: zwave.switchAllV1.switchAllGet() */
public abstract class SwitchAllV1 {
    public abstract SwitchAllGet switchAllGet();

    public abstract SwitchAllGet switchAllGet(Map<String, Object> properties);

    public abstract SwitchAllOff switchAllOff();

    public abstract SwitchAllOff switchAllOff(Map<String, Object> properties);

    public abstract SwitchAllOn switchAllOn();

    public abstract SwitchAllOn switchAllOn(Map<String, Object> properties);

    public abstract SwitchAllReport switchAllReport();

    public abstract SwitchAllReport switchAllReport(Map<String, Object> properties);

    public abstract SwitchAllSet switchAllSet();

    public abstract SwitchAllSet switchAllSet(Map<String, Object> properties);
}
