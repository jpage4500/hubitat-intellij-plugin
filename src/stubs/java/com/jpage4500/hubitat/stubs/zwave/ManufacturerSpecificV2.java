package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.manufacturerspecificv2.DeviceSpecificGet;
import hubitat.zwave.commands.manufacturerspecificv2.DeviceSpecificReport;
import hubitat.zwave.commands.manufacturerspecificv2.ManufacturerSpecificGet;
import hubitat.zwave.commands.manufacturerspecificv2.ManufacturerSpecificReport;

import java.util.Map;

/** zwave.manufacturerSpecificV2: the commands of Z-Wave command class manufacturerspecificv2, eg: zwave.manufacturerSpecificV2.deviceSpecificGet() */
public abstract class ManufacturerSpecificV2 {
    public abstract DeviceSpecificGet deviceSpecificGet();

    public abstract DeviceSpecificGet deviceSpecificGet(Map<String, Object> properties);

    public abstract DeviceSpecificReport deviceSpecificReport();

    public abstract DeviceSpecificReport deviceSpecificReport(Map<String, Object> properties);

    public abstract ManufacturerSpecificGet manufacturerSpecificGet();

    public abstract ManufacturerSpecificGet manufacturerSpecificGet(Map<String, Object> properties);

    public abstract ManufacturerSpecificReport manufacturerSpecificReport();

    public abstract ManufacturerSpecificReport manufacturerSpecificReport(Map<String, Object> properties);
}
