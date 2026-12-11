package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.wakeupv2.WakeUpIntervalCapabilitiesGet;
import hubitat.zwave.commands.wakeupv2.WakeUpIntervalCapabilitiesReport;
import hubitat.zwave.commands.wakeupv2.WakeUpIntervalGet;
import hubitat.zwave.commands.wakeupv2.WakeUpIntervalReport;
import hubitat.zwave.commands.wakeupv2.WakeUpIntervalSet;
import hubitat.zwave.commands.wakeupv2.WakeUpNoMoreInformation;
import hubitat.zwave.commands.wakeupv2.WakeUpNotification;

import java.util.Map;

/** zwave.wakeUpV2: the commands of Z-Wave command class wakeupv2, eg: zwave.wakeUpV2.wakeUpIntervalCapabilitiesGet() */
public abstract class WakeUpV2 {
    public abstract WakeUpIntervalCapabilitiesGet wakeUpIntervalCapabilitiesGet();

    public abstract WakeUpIntervalCapabilitiesGet wakeUpIntervalCapabilitiesGet(Map<String, Object> properties);

    public abstract WakeUpIntervalCapabilitiesReport wakeUpIntervalCapabilitiesReport();

    public abstract WakeUpIntervalCapabilitiesReport wakeUpIntervalCapabilitiesReport(Map<String, Object> properties);

    public abstract WakeUpIntervalGet wakeUpIntervalGet();

    public abstract WakeUpIntervalGet wakeUpIntervalGet(Map<String, Object> properties);

    public abstract WakeUpIntervalReport wakeUpIntervalReport();

    public abstract WakeUpIntervalReport wakeUpIntervalReport(Map<String, Object> properties);

    public abstract WakeUpIntervalSet wakeUpIntervalSet();

    public abstract WakeUpIntervalSet wakeUpIntervalSet(Map<String, Object> properties);

    public abstract WakeUpNoMoreInformation wakeUpNoMoreInformation();

    public abstract WakeUpNoMoreInformation wakeUpNoMoreInformation(Map<String, Object> properties);

    public abstract WakeUpNotification wakeUpNotification();

    public abstract WakeUpNotification wakeUpNotification(Map<String, Object> properties);
}
