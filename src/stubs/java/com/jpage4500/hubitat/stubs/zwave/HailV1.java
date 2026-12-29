package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.hailv1.Hail;

import java.util.Map;

/** zwave.hailV1: the commands of Z-Wave command class hailv1, eg: zwave.hailV1.hail() */
public abstract class HailV1 {
    public abstract Hail hail();

    public abstract Hail hail(Map<String, Object> properties);
}
