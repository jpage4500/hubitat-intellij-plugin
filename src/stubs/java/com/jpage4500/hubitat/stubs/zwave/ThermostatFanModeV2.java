package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.thermostatfanmodev2.ThermostatFanModeGet;
import hubitat.zwave.commands.thermostatfanmodev2.ThermostatFanModeReport;
import hubitat.zwave.commands.thermostatfanmodev2.ThermostatFanModeSet;
import hubitat.zwave.commands.thermostatfanmodev2.ThermostatFanModeSupportedGet;
import hubitat.zwave.commands.thermostatfanmodev2.ThermostatFanModeSupportedReport;

import java.util.Map;

/** zwave.thermostatFanModeV2: the commands of Z-Wave command class thermostatfanmodev2, eg: zwave.thermostatFanModeV2.thermostatFanModeGet() */
public abstract class ThermostatFanModeV2 {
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
