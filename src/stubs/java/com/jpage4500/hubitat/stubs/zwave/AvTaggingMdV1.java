package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.avtaggingmdv1.AvTaggingMdGet;
import hubitat.zwave.commands.avtaggingmdv1.AvTaggingMdReport;

import java.util.Map;

/** zwave.avTaggingMdV1: the commands of Z-Wave command class avtaggingmdv1, eg: zwave.avTaggingMdV1.avTaggingMdGet() */
public abstract class AvTaggingMdV1 {
    public abstract AvTaggingMdGet avTaggingMdGet();

    public abstract AvTaggingMdGet avTaggingMdGet(Map<String, Object> properties);

    public abstract AvTaggingMdReport avTaggingMdReport();

    public abstract AvTaggingMdReport avTaggingMdReport(Map<String, Object> properties);
}
