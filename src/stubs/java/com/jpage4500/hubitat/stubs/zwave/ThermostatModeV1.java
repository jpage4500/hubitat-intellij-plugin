package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.thermostatmodev1.ThermostatModeGet;
import hubitat.zwave.commands.thermostatmodev1.ThermostatModeReport;
import hubitat.zwave.commands.thermostatmodev1.ThermostatModeSet;
import hubitat.zwave.commands.thermostatmodev1.ThermostatModeSupportedGet;
import hubitat.zwave.commands.thermostatmodev1.ThermostatModeSupportedReport;

import java.util.Map;

/** zwave.thermostatModeV1: the commands of Z-Wave command class thermostatmodev1, eg: zwave.thermostatModeV1.thermostatModeGet() */
public abstract class ThermostatModeV1 {
    public abstract ThermostatModeGet thermostatModeGet();

    public abstract ThermostatModeGet thermostatModeGet(Map<String, Object> properties);

    public abstract ThermostatModeReport thermostatModeReport();

    public abstract ThermostatModeReport thermostatModeReport(Map<String, Object> properties);

    public abstract ThermostatModeSet thermostatModeSet();

    public abstract ThermostatModeSet thermostatModeSet(Map<String, Object> properties);

    public abstract ThermostatModeSupportedGet thermostatModeSupportedGet();

    public abstract ThermostatModeSupportedGet thermostatModeSupportedGet(Map<String, Object> properties);

    public abstract ThermostatModeSupportedReport thermostatModeSupportedReport();

    public abstract ThermostatModeSupportedReport thermostatModeSupportedReport(Map<String, Object> properties);
}
