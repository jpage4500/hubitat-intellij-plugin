package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.ratetblconfigv1.RateTblRemove;
import hubitat.zwave.commands.ratetblconfigv1.RateTblSet;

import java.util.Map;

/** zwave.rateTblConfigV1: the commands of Z-Wave command class ratetblconfigv1, eg: zwave.rateTblConfigV1.rateTblRemove() */
public abstract class RateTblConfigV1 {
    public abstract RateTblRemove rateTblRemove();

    public abstract RateTblRemove rateTblRemove(Map<String, Object> properties);

    public abstract RateTblSet rateTblSet();

    public abstract RateTblSet rateTblSet(Map<String, Object> properties);
}
