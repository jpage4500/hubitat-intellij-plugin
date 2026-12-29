package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.antitheftv3.AntitheftGet;
import hubitat.zwave.commands.antitheftv3.AntitheftReport;
import hubitat.zwave.commands.antitheftv3.AntitheftSet;

import java.util.Map;

/** zwave.antitheftV3: the commands of Z-Wave command class antitheftv3, eg: zwave.antitheftV3.antitheftGet() */
public abstract class AntitheftV3 {
    public abstract AntitheftGet antitheftGet();

    public abstract AntitheftGet antitheftGet(Map<String, Object> properties);

    public abstract AntitheftReport antitheftReport();

    public abstract AntitheftReport antitheftReport(Map<String, Object> properties);

    public abstract AntitheftSet antitheftSet();

    public abstract AntitheftSet antitheftSet(Map<String, Object> properties);
}
