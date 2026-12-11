package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.basicv2.BasicGet;
import hubitat.zwave.commands.basicv2.BasicReport;
import hubitat.zwave.commands.basicv2.BasicSet;

import java.util.Map;

/** zwave.basicV2: the commands of Z-Wave command class basicv2, eg: zwave.basicV2.basicGet() */
public abstract class BasicV2 {
    public abstract BasicGet basicGet();

    public abstract BasicGet basicGet(Map<String, Object> properties);

    public abstract BasicReport basicReport();

    public abstract BasicReport basicReport(Map<String, Object> properties);

    public abstract BasicSet basicSet();

    public abstract BasicSet basicSet(Map<String, Object> properties);
}
