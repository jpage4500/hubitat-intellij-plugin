package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.humiditycontrolmodev2.HumidityControlModeGet;
import hubitat.zwave.commands.humiditycontrolmodev2.HumidityControlModeReport;
import hubitat.zwave.commands.humiditycontrolmodev2.HumidityControlModeSet;
import hubitat.zwave.commands.humiditycontrolmodev2.HumidityControlModeSupportedGet;
import hubitat.zwave.commands.humiditycontrolmodev2.HumidityControlModeSupportedReport;

import java.util.Map;

/** zwave.humidityControlModeV2: the commands of Z-Wave command class humiditycontrolmodev2, eg: zwave.humidityControlModeV2.humidityControlModeGet() */
public abstract class HumidityControlModeV2 {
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
