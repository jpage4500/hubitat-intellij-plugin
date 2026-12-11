package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.thermostatsetbackv1.ThermostatSetbackGet;
import hubitat.zwave.commands.thermostatsetbackv1.ThermostatSetbackReport;
import hubitat.zwave.commands.thermostatsetbackv1.ThermostatSetbackSet;

import java.util.Map;

/** zwave.thermostatSetbackV1: the commands of Z-Wave command class thermostatsetbackv1, eg: zwave.thermostatSetbackV1.thermostatSetbackGet() */
public abstract class ThermostatSetbackV1 {
    public abstract ThermostatSetbackGet thermostatSetbackGet();

    public abstract ThermostatSetbackGet thermostatSetbackGet(Map<String, Object> properties);

    public abstract ThermostatSetbackReport thermostatSetbackReport();

    public abstract ThermostatSetbackReport thermostatSetbackReport(Map<String, Object> properties);

    public abstract ThermostatSetbackSet thermostatSetbackSet();

    public abstract ThermostatSetbackSet thermostatSetbackSet(Map<String, Object> properties);
}
