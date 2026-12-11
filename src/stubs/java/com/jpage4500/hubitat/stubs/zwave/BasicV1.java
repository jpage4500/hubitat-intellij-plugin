package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.basicv1.BasicGet;
import hubitat.zwave.commands.basicv1.BasicReport;
import hubitat.zwave.commands.basicv1.BasicSet;

import java.util.Map;

/** zwave.basicV1: the commands of Z-Wave command class basicv1, eg: zwave.basicV1.basicGet() */
public abstract class BasicV1 {
    public abstract BasicGet basicGet();

    public abstract BasicGet basicGet(Map<String, Object> properties);

    public abstract BasicReport basicReport();

    public abstract BasicReport basicReport(Map<String, Object> properties);

    public abstract BasicSet basicSet();

    public abstract BasicSet basicSet(Map<String, Object> properties);
}
