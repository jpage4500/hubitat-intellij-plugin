package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.thermostatoperatingstatev1.ThermostatOperatingStateGet;
import hubitat.zwave.commands.thermostatoperatingstatev1.ThermostatOperatingStateReport;

import java.util.Map;

/** zwave.thermostatOperatingStateV1: the commands of Z-Wave command class thermostatoperatingstatev1, eg: zwave.thermostatOperatingStateV1.thermostatOperatingStateGet() */
public abstract class ThermostatOperatingStateV1 {
    public abstract ThermostatOperatingStateGet thermostatOperatingStateGet();

    public abstract ThermostatOperatingStateGet thermostatOperatingStateGet(Map<String, Object> properties);

    public abstract ThermostatOperatingStateReport thermostatOperatingStateReport();

    public abstract ThermostatOperatingStateReport thermostatOperatingStateReport(Map<String, Object> properties);
}
