package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.multicmdv1.MultiCmdEncap;

import java.util.Map;

/** zwave.multiCmdV1: the commands of Z-Wave command class multicmdv1, eg: zwave.multiCmdV1.multiCmdEncap() */
public abstract class MultiCmdV1 {
    public abstract MultiCmdEncap multiCmdEncap();

    public abstract MultiCmdEncap multiCmdEncap(Map<String, Object> properties);
}
