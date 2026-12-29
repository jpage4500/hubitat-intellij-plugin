package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.thermostatsetpointv1.ThermostatSetpointGet;
import hubitat.zwave.commands.thermostatsetpointv1.ThermostatSetpointReport;
import hubitat.zwave.commands.thermostatsetpointv1.ThermostatSetpointSet;
import hubitat.zwave.commands.thermostatsetpointv1.ThermostatSetpointSupportedGet;
import hubitat.zwave.commands.thermostatsetpointv1.ThermostatSetpointSupportedReport;

import java.util.Map;

/** zwave.thermostatSetpointV1: the commands of Z-Wave command class thermostatsetpointv1, eg: zwave.thermostatSetpointV1.thermostatSetpointGet() */
public abstract class ThermostatSetpointV1 {
    public abstract ThermostatSetpointGet thermostatSetpointGet();

    public abstract ThermostatSetpointGet thermostatSetpointGet(Map<String, Object> properties);

    public abstract ThermostatSetpointReport thermostatSetpointReport();

    public abstract ThermostatSetpointReport thermostatSetpointReport(Map<String, Object> properties);

    public abstract ThermostatSetpointSet thermostatSetpointSet();

    public abstract ThermostatSetpointSet thermostatSetpointSet(Map<String, Object> properties);

    public abstract ThermostatSetpointSupportedGet thermostatSetpointSupportedGet();

    public abstract ThermostatSetpointSupportedGet thermostatSetpointSupportedGet(Map<String, Object> properties);

    public abstract ThermostatSetpointSupportedReport thermostatSetpointSupportedReport();

    public abstract ThermostatSetpointSupportedReport thermostatSetpointSupportedReport(Map<String, Object> properties);
}
