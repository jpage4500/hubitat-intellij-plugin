package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.wakeupv1.WakeUpIntervalGet;
import hubitat.zwave.commands.wakeupv1.WakeUpIntervalReport;
import hubitat.zwave.commands.wakeupv1.WakeUpIntervalSet;
import hubitat.zwave.commands.wakeupv1.WakeUpNoMoreInformation;
import hubitat.zwave.commands.wakeupv1.WakeUpNotification;

import java.util.Map;

/** zwave.wakeUpV1: the commands of Z-Wave command class wakeupv1, eg: zwave.wakeUpV1.wakeUpIntervalGet() */
public abstract class WakeUpV1 {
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
