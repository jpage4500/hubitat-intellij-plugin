package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.humiditycontrolmodev1.HumidityControlModeGet;
import hubitat.zwave.commands.humiditycontrolmodev1.HumidityControlModeReport;
import hubitat.zwave.commands.humiditycontrolmodev1.HumidityControlModeSet;
import hubitat.zwave.commands.humiditycontrolmodev1.HumidityControlModeSupportedGet;
import hubitat.zwave.commands.humiditycontrolmodev1.HumidityControlModeSupportedReport;

import java.util.Map;

/** zwave.humidityControlModeV1: the commands of Z-Wave command class humiditycontrolmodev1, eg: zwave.humidityControlModeV1.humidityControlModeGet() */
public abstract class HumidityControlModeV1 {
    public abstract HumidityControlModeGet humidityControlModeGet();

    public abstract HumidityControlModeGet humidityControlModeGet(Map<String, Object> properties);

    public abstract HumidityControlModeReport humidityControlModeReport();

    public abstract HumidityControlModeReport humidityControlModeReport(Map<String, Object> properties);

    public abstract HumidityControlModeSet humidityControlModeSet();

    public abstract HumidityControlModeSet humidityControlModeSet(Map<String, Object> properties);

    public abstract HumidityControlModeSupportedGet humidityControlModeSupportedGet();

    public abstract HumidityControlModeSupportedGet humidityControlModeSupportedGet(Map<String, Object> properties);

    public abstract HumidityControlModeSupportedReport humidityControlModeSupportedReport();

    public abstract HumidityControlModeSupportedReport humidityControlModeSupportedReport(Map<String, Object> properties);
}
