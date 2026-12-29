package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.manufacturerspecificv1.ManufacturerSpecificGet;
import hubitat.zwave.commands.manufacturerspecificv1.ManufacturerSpecificReport;

import java.util.Map;

/** zwave.manufacturerSpecificV1: the commands of Z-Wave command class manufacturerspecificv1, eg: zwave.manufacturerSpecificV1.manufacturerSpecificGet() */
public abstract class ManufacturerSpecificV1 {
    public abstract ManufacturerSpecificGet manufacturerSpecificGet();

    public abstract ManufacturerSpecificGet manufacturerSpecificGet(Map<String, Object> properties);

    public abstract ManufacturerSpecificReport manufacturerSpecificReport();

    public abstract ManufacturerSpecificReport manufacturerSpecificReport(Map<String, Object> properties);
}
