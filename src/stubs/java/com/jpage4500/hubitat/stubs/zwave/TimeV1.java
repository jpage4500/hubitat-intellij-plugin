package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.timev1.DateGet;
import hubitat.zwave.commands.timev1.DateReport;
import hubitat.zwave.commands.timev1.TimeGet;
import hubitat.zwave.commands.timev1.TimeReport;

import java.util.Map;

/** zwave.timeV1: the commands of Z-Wave command class timev1, eg: zwave.timeV1.dateGet() */
public abstract class TimeV1 {
    public abstract DateGet dateGet();

    public abstract DateGet dateGet(Map<String, Object> properties);

    public abstract DateReport dateReport();

    public abstract DateReport dateReport(Map<String, Object> properties);

    public abstract TimeGet timeGet();

    public abstract TimeGet timeGet(Map<String, Object> properties);

    public abstract TimeReport timeReport();

    public abstract TimeReport timeReport(Map<String, Object> properties);
}
