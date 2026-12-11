package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.thermostatoperatingstatev2.ThermostatOperatingLoggingSupportedReport;
import hubitat.zwave.commands.thermostatoperatingstatev2.ThermostatOperatingStateGet;
import hubitat.zwave.commands.thermostatoperatingstatev2.ThermostatOperatingStateLoggingGet;
import hubitat.zwave.commands.thermostatoperatingstatev2.ThermostatOperatingStateLoggingReport;
import hubitat.zwave.commands.thermostatoperatingstatev2.ThermostatOperatingStateLoggingSupportedGet;
import hubitat.zwave.commands.thermostatoperatingstatev2.ThermostatOperatingStateReport;

import java.util.Map;

/** zwave.thermostatOperatingStateV2: the commands of Z-Wave command class thermostatoperatingstatev2, eg: zwave.thermostatOperatingStateV2.thermostatOperatingLoggingSupportedReport() */
public abstract class ThermostatOperatingStateV2 {
    public abstract ThermostatOperatingLoggingSupportedReport thermostatOperatingLoggingSupportedReport();

    public abstract ThermostatOperatingLoggingSupportedReport thermostatOperatingLoggingSupportedReport(Map<String, Object> properties);

    public abstract ThermostatOperatingStateGet thermostatOperatingStateGet();

    public abstract ThermostatOperatingStateGet thermostatOperatingStateGet(Map<String, Object> properties);

    public abstract ThermostatOperatingStateLoggingGet thermostatOperatingStateLoggingGet();

    public abstract ThermostatOperatingStateLoggingGet thermostatOperatingStateLoggingGet(Map<String, Object> properties);

    public abstract ThermostatOperatingStateLoggingReport thermostatOperatingStateLoggingReport();

    public abstract ThermostatOperatingStateLoggingReport thermostatOperatingStateLoggingReport(Map<String, Object> properties);

    public abstract ThermostatOperatingStateLoggingSupportedGet thermostatOperatingStateLoggingSupportedGet();

    public abstract ThermostatOperatingStateLoggingSupportedGet thermostatOperatingStateLoggingSupportedGet(Map<String, Object> properties);

    public abstract ThermostatOperatingStateReport thermostatOperatingStateReport();

    public abstract ThermostatOperatingStateReport thermostatOperatingStateReport(Map<String, Object> properties);
}
