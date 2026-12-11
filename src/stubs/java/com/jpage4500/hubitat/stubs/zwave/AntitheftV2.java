package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.antitheftv2.AntitheftGet;
import hubitat.zwave.commands.antitheftv2.AntitheftReport;
import hubitat.zwave.commands.antitheftv2.AntitheftSet;

import java.util.Map;

/** zwave.antitheftV2: the commands of Z-Wave command class antitheftv2, eg: zwave.antitheftV2.antitheftGet() */
public abstract class AntitheftV2 {
    public abstract AntitheftGet antitheftGet();

    public abstract AntitheftGet antitheftGet(Map<String, Object> properties);

    public abstract AntitheftReport antitheftReport();

    public abstract AntitheftReport antitheftReport(Map<String, Object> properties);

    public abstract AntitheftSet antitheftSet();

    public abstract AntitheftSet antitheftSet(Map<String, Object> properties);
}
