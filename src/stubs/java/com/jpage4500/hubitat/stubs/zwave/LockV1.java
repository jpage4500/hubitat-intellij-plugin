package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.lockv1.LockGet;
import hubitat.zwave.commands.lockv1.LockReport;
import hubitat.zwave.commands.lockv1.LockSet;

import java.util.Map;

/** zwave.lockV1: the commands of Z-Wave command class lockv1, eg: zwave.lockV1.lockGet() */
public abstract class LockV1 {
    public abstract LockGet lockGet();

    public abstract LockGet lockGet(Map<String, Object> properties);

    public abstract LockReport lockReport();

    public abstract LockReport lockReport(Map<String, Object> properties);

    public abstract LockSet lockSet();

    public abstract LockSet lockSet(Map<String, Object> properties);
}
