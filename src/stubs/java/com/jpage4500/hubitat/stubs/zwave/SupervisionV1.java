package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.supervisionv1.SupervisionGet;
import hubitat.zwave.commands.supervisionv1.SupervisionReport;

import java.util.Map;

/** zwave.supervisionV1: the commands of Z-Wave command class supervisionv1, eg: zwave.supervisionV1.supervisionGet() */
public abstract class SupervisionV1 {
    public abstract SupervisionGet supervisionGet();

    public abstract SupervisionGet supervisionGet(Map<String, Object> properties);

    public abstract SupervisionReport supervisionReport();

    public abstract SupervisionReport supervisionReport(Map<String, Object> properties);
}
