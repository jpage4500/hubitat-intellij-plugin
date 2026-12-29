package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.timev2.DateGet;
import hubitat.zwave.commands.timev2.DateReport;
import hubitat.zwave.commands.timev2.TimeGet;
import hubitat.zwave.commands.timev2.TimeOffsetGet;
import hubitat.zwave.commands.timev2.TimeOffsetReport;
import hubitat.zwave.commands.timev2.TimeOffsetSet;
import hubitat.zwave.commands.timev2.TimeReport;

import java.util.Map;

/** zwave.timeV2: the commands of Z-Wave command class timev2, eg: zwave.timeV2.dateGet() */
public abstract class TimeV2 {
    public abstract DateGet dateGet();

    public abstract DateGet dateGet(Map<String, Object> properties);

    public abstract DateReport dateReport();

    public abstract DateReport dateReport(Map<String, Object> properties);

    public abstract TimeGet timeGet();

    public abstract TimeGet timeGet(Map<String, Object> properties);

    public abstract TimeOffsetGet timeOffsetGet();

    public abstract TimeOffsetGet timeOffsetGet(Map<String, Object> properties);

    public abstract TimeOffsetReport timeOffsetReport();

    public abstract TimeOffsetReport timeOffsetReport(Map<String, Object> properties);

    public abstract TimeOffsetSet timeOffsetSet();

    public abstract TimeOffsetSet timeOffsetSet(Map<String, Object> properties);

    public abstract TimeReport timeReport();

    public abstract TimeReport timeReport(Map<String, Object> properties);
}
