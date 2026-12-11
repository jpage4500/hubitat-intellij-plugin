package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.avcontentsearchmdv1.AvContentSearchMdGet;
import hubitat.zwave.commands.avcontentsearchmdv1.AvContentSearchMdReport;

import java.util.Map;

/** zwave.avContentSearchMdV1: the commands of Z-Wave command class avcontentsearchmdv1, eg: zwave.avContentSearchMdV1.avContentSearchMdGet() */
public abstract class AvContentSearchMdV1 {
    public abstract AvContentSearchMdGet avContentSearchMdGet();

    public abstract AvContentSearchMdGet avContentSearchMdGet(Map<String, Object> properties);

    public abstract AvContentSearchMdReport avContentSearchMdReport();

    public abstract AvContentSearchMdReport avContentSearchMdReport(Map<String, Object> properties);
}
