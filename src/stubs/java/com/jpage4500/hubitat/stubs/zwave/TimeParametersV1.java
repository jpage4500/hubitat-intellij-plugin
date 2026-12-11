package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.timeparametersv1.TimeParametersGet;
import hubitat.zwave.commands.timeparametersv1.TimeParametersReport;
import hubitat.zwave.commands.timeparametersv1.TimeParametersSet;

import java.util.Map;

/** zwave.timeParametersV1: the commands of Z-Wave command class timeparametersv1, eg: zwave.timeParametersV1.timeParametersGet() */
public abstract class TimeParametersV1 {
    public abstract TimeParametersGet timeParametersGet();

    public abstract TimeParametersGet timeParametersGet(Map<String, Object> properties);

    public abstract TimeParametersReport timeParametersReport();

    public abstract TimeParametersReport timeParametersReport(Map<String, Object> properties);

    public abstract TimeParametersSet timeParametersSet();

    public abstract TimeParametersSet timeParametersSet(Map<String, Object> properties);
}
