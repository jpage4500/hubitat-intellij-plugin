package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.indicatorv3.IndicatorGet;
import hubitat.zwave.commands.indicatorv3.IndicatorReport;
import hubitat.zwave.commands.indicatorv3.IndicatorSet;
import hubitat.zwave.commands.indicatorv3.IndicatorSupportedGet;
import hubitat.zwave.commands.indicatorv3.IndicatorSupportedReport;

import java.util.Map;

/** zwave.indicatorV3: the commands of Z-Wave command class indicatorv3, eg: zwave.indicatorV3.indicatorGet() */
public abstract class IndicatorV3 {
    public abstract IndicatorGet indicatorGet();

    public abstract IndicatorGet indicatorGet(Map<String, Object> properties);

    public abstract IndicatorReport indicatorReport();

    public abstract IndicatorReport indicatorReport(Map<String, Object> properties);

    public abstract IndicatorSet indicatorSet();

    public abstract IndicatorSet indicatorSet(Map<String, Object> properties);

    public abstract IndicatorSupportedGet indicatorSupportedGet();

    public abstract IndicatorSupportedGet indicatorSupportedGet(Map<String, Object> properties);

    public abstract IndicatorSupportedReport indicatorSupportedReport();

    public abstract IndicatorSupportedReport indicatorSupportedReport(Map<String, Object> properties);
}
