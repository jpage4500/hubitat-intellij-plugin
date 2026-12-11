package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.thermostatfanstatev1.ThermostatFanStateGet;
import hubitat.zwave.commands.thermostatfanstatev1.ThermostatFanStateReport;

import java.util.Map;

/** zwave.thermostatFanStateV1: the commands of Z-Wave command class thermostatfanstatev1, eg: zwave.thermostatFanStateV1.thermostatFanStateGet() */
public abstract class ThermostatFanStateV1 {
    public abstract ThermostatFanStateGet thermostatFanStateGet();

    public abstract ThermostatFanStateGet thermostatFanStateGet(Map<String, Object> properties);

    public abstract ThermostatFanStateReport thermostatFanStateReport();

    public abstract ThermostatFanStateReport thermostatFanStateReport(Map<String, Object> properties);
}
