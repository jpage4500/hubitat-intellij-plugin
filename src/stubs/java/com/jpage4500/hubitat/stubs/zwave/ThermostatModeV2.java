package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.thermostatmodev2.ThermostatModeGet;
import hubitat.zwave.commands.thermostatmodev2.ThermostatModeReport;
import hubitat.zwave.commands.thermostatmodev2.ThermostatModeSet;
import hubitat.zwave.commands.thermostatmodev2.ThermostatModeSupportedGet;
import hubitat.zwave.commands.thermostatmodev2.ThermostatModeSupportedReport;

import java.util.Map;

/** zwave.thermostatModeV2: the commands of Z-Wave command class thermostatmodev2, eg: zwave.thermostatModeV2.thermostatModeGet() */
public abstract class ThermostatModeV2 {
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
