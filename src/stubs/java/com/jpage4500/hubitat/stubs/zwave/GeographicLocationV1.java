package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.geographiclocationv1.GeographicLocationGet;
import hubitat.zwave.commands.geographiclocationv1.GeographicLocationReport;
import hubitat.zwave.commands.geographiclocationv1.GeographicLocationSet;

import java.util.Map;

/** zwave.geographicLocationV1: the commands of Z-Wave command class geographiclocationv1, eg: zwave.geographicLocationV1.geographicLocationGet() */
public abstract class GeographicLocationV1 {
    public abstract GeographicLocationGet geographicLocationGet();

    public abstract GeographicLocationGet geographicLocationGet(Map<String, Object> properties);

    public abstract GeographicLocationReport geographicLocationReport();

    public abstract GeographicLocationReport geographicLocationReport(Map<String, Object> properties);

    public abstract GeographicLocationSet geographicLocationSet();

    public abstract GeographicLocationSet geographicLocationSet(Map<String, Object> properties);
}
