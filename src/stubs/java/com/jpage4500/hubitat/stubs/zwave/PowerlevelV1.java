package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.powerlevelv1.PowerlevelGet;
import hubitat.zwave.commands.powerlevelv1.PowerlevelReport;
import hubitat.zwave.commands.powerlevelv1.PowerlevelSet;
import hubitat.zwave.commands.powerlevelv1.PowerlevelTestNodeGet;
import hubitat.zwave.commands.powerlevelv1.PowerlevelTestNodeReport;
import hubitat.zwave.commands.powerlevelv1.PowerlevelTestNodeSet;

import java.util.Map;

/** zwave.powerlevelV1: the commands of Z-Wave command class powerlevelv1, eg: zwave.powerlevelV1.powerlevelGet() */
public abstract class PowerlevelV1 {
    public abstract PowerlevelGet powerlevelGet();

    public abstract PowerlevelGet powerlevelGet(Map<String, Object> properties);

    public abstract PowerlevelReport powerlevelReport();

    public abstract PowerlevelReport powerlevelReport(Map<String, Object> properties);

    public abstract PowerlevelSet powerlevelSet();

    public abstract PowerlevelSet powerlevelSet(Map<String, Object> properties);

    public abstract PowerlevelTestNodeGet powerlevelTestNodeGet();

    public abstract PowerlevelTestNodeGet powerlevelTestNodeGet(Map<String, Object> properties);

    public abstract PowerlevelTestNodeReport powerlevelTestNodeReport();

    public abstract PowerlevelTestNodeReport powerlevelTestNodeReport(Map<String, Object> properties);

    public abstract PowerlevelTestNodeSet powerlevelTestNodeSet();

    public abstract PowerlevelTestNodeSet powerlevelTestNodeSet(Map<String, Object> properties);
}
