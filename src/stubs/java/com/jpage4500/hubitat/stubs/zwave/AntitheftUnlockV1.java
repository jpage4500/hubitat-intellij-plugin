package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.antitheftunlockv1.AntitheftUnlockSet;
import hubitat.zwave.commands.antitheftunlockv1.AntitheftUnlockStateGet;

import java.util.Map;

/** zwave.antitheftUnlockV1: the commands of Z-Wave command class antitheftunlockv1, eg: zwave.antitheftUnlockV1.antitheftUnlockSet() */
public abstract class AntitheftUnlockV1 {
    public abstract AntitheftUnlockSet antitheftUnlockSet();

    public abstract AntitheftUnlockSet antitheftUnlockSet(Map<String, Object> properties);

    public abstract AntitheftUnlockStateGet antitheftUnlockStateGet();

    public abstract AntitheftUnlockStateGet antitheftUnlockStateGet(Map<String, Object> properties);
}
