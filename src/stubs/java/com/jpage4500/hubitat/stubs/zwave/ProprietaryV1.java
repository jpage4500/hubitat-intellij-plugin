package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.proprietaryv1.ProprietaryGet;
import hubitat.zwave.commands.proprietaryv1.ProprietaryReport;
import hubitat.zwave.commands.proprietaryv1.ProprietarySet;

import java.util.Map;

/** zwave.proprietaryV1: the commands of Z-Wave command class proprietaryv1, eg: zwave.proprietaryV1.proprietaryGet() */
public abstract class ProprietaryV1 {
    public abstract ProprietaryGet proprietaryGet();

    public abstract ProprietaryGet proprietaryGet(Map<String, Object> properties);

    public abstract ProprietaryReport proprietaryReport();

    public abstract ProprietaryReport proprietaryReport(Map<String, Object> properties);

    public abstract ProprietarySet proprietarySet();

    public abstract ProprietarySet proprietarySet(Map<String, Object> properties);
}
