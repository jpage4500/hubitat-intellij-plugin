package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.thermostatfanmodev1.ThermostatFanModeGet;
import hubitat.zwave.commands.thermostatfanmodev1.ThermostatFanModeReport;
import hubitat.zwave.commands.thermostatfanmodev1.ThermostatFanModeSet;
import hubitat.zwave.commands.thermostatfanmodev1.ThermostatFanModeSupportedGet;
import hubitat.zwave.commands.thermostatfanmodev1.ThermostatFanModeSupportedReport;

import java.util.Map;

/** zwave.thermostatFanModeV1: the commands of Z-Wave command class thermostatfanmodev1, eg: zwave.thermostatFanModeV1.thermostatFanModeGet() */
public abstract class ThermostatFanModeV1 {
    public abstract ThermostatFanModeGet thermostatFanModeGet();

    public abstract ThermostatFanModeGet thermostatFanModeGet(Map<String, Object> properties);

    public abstract ThermostatFanModeReport thermostatFanModeReport();

    public abstract ThermostatFanModeReport thermostatFanModeReport(Map<String, Object> properties);

    public abstract ThermostatFanModeSet thermostatFanModeSet();

    public abstract ThermostatFanModeSet thermostatFanModeSet(Map<String, Object> properties);

    public abstract ThermostatFanModeSupportedGet thermostatFanModeSupportedGet();

    public abstract ThermostatFanModeSupportedGet thermostatFanModeSupportedGet(Map<String, Object> properties);

    public abstract ThermostatFanModeSupportedReport thermostatFanModeSupportedReport();

    public abstract ThermostatFanModeSupportedReport thermostatFanModeSupportedReport(Map<String, Object> properties);
}
