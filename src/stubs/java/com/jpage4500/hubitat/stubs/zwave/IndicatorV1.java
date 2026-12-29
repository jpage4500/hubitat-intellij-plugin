package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.indicatorv1.IndicatorGet;
import hubitat.zwave.commands.indicatorv1.IndicatorReport;
import hubitat.zwave.commands.indicatorv1.IndicatorSet;

import java.util.Map;

/** zwave.indicatorV1: the commands of Z-Wave command class indicatorv1, eg: zwave.indicatorV1.indicatorGet() */
public abstract class IndicatorV1 {
    public abstract IndicatorGet indicatorGet();

    public abstract IndicatorGet indicatorGet(Map<String, Object> properties);

    public abstract IndicatorReport indicatorReport();

    public abstract IndicatorReport indicatorReport(Map<String, Object> properties);

    public abstract IndicatorSet indicatorSet();

    public abstract IndicatorSet indicatorSet(Map<String, Object> properties);
}
