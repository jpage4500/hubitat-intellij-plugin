package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.thermostatsetpointv2.ThermostatSetpointGet;
import hubitat.zwave.commands.thermostatsetpointv2.ThermostatSetpointReport;
import hubitat.zwave.commands.thermostatsetpointv2.ThermostatSetpointSet;
import hubitat.zwave.commands.thermostatsetpointv2.ThermostatSetpointSupportedGet;
import hubitat.zwave.commands.thermostatsetpointv2.ThermostatSetpointSupportedReport;

import java.util.Map;

/** zwave.thermostatSetpointV2: the commands of Z-Wave command class thermostatsetpointv2, eg: zwave.thermostatSetpointV2.thermostatSetpointGet() */
public abstract class ThermostatSetpointV2 {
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
