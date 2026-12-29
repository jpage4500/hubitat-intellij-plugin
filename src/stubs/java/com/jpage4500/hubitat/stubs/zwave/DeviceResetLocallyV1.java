package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.deviceresetlocallyv1.DeviceResetLocallyNotification;

import java.util.Map;

/** zwave.deviceResetLocallyV1: the commands of Z-Wave command class deviceresetlocallyv1, eg: zwave.deviceResetLocallyV1.deviceResetLocallyNotification() */
public abstract class DeviceResetLocallyV1 {
    public abstract DeviceResetLocallyNotification deviceResetLocallyNotification();

    public abstract DeviceResetLocallyNotification deviceResetLocallyNotification(Map<String, Object> properties);
}
