package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.antitheftv1.AntitheftGet;
import hubitat.zwave.commands.antitheftv1.AntitheftReport;
import hubitat.zwave.commands.antitheftv1.AntitheftSet;

import java.util.Map;

/** zwave.antitheftV1: the commands of Z-Wave command class antitheftv1, eg: zwave.antitheftV1.antitheftGet() */
public abstract class AntitheftV1 {
    public abstract AntitheftGet antitheftGet();

    public abstract AntitheftGet antitheftGet(Map<String, Object> properties);

    public abstract AntitheftReport antitheftReport();

    public abstract AntitheftReport antitheftReport(Map<String, Object> properties);

    public abstract AntitheftSet antitheftSet();

    public abstract AntitheftSet antitheftSet(Map<String, Object> properties);
}
