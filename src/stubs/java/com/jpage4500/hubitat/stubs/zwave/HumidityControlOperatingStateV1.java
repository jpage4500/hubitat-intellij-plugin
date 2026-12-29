package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.humiditycontroloperatingstatev1.HumidityControlOperatingStateGet;
import hubitat.zwave.commands.humiditycontroloperatingstatev1.HumidityControlOperatingStateReport;

import java.util.Map;

/** zwave.humidityControlOperatingStateV1: the commands of Z-Wave command class humiditycontroloperatingstatev1, eg: zwave.humidityControlOperatingStateV1.humidityControlOperatingStateGet() */
public abstract class HumidityControlOperatingStateV1 {
    public abstract HumidityControlOperatingStateGet humidityControlOperatingStateGet();

    public abstract HumidityControlOperatingStateGet humidityControlOperatingStateGet(Map<String, Object> properties);

    public abstract HumidityControlOperatingStateReport humidityControlOperatingStateReport();

    public abstract HumidityControlOperatingStateReport humidityControlOperatingStateReport(Map<String, Object> properties);
}
