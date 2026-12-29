package com.jpage4500.hubitat.stubs.zwave;

import hubitat.zwave.commands.thermostatheatingv1.ThermostatHeatingModeGet;
import hubitat.zwave.commands.thermostatheatingv1.ThermostatHeatingModeReport;
import hubitat.zwave.commands.thermostatheatingv1.ThermostatHeatingModeSet;
import hubitat.zwave.commands.thermostatheatingv1.ThermostatHeatingRelayStatusGet;
import hubitat.zwave.commands.thermostatheatingv1.ThermostatHeatingRelayStatusReport;
import hubitat.zwave.commands.thermostatheatingv1.ThermostatHeatingSetpointGet;
import hubitat.zwave.commands.thermostatheatingv1.ThermostatHeatingSetpointReport;
import hubitat.zwave.commands.thermostatheatingv1.ThermostatHeatingSetpointSet;
import hubitat.zwave.commands.thermostatheatingv1.ThermostatHeatingStatusGet;
import hubitat.zwave.commands.thermostatheatingv1.ThermostatHeatingStatusReport;
import hubitat.zwave.commands.thermostatheatingv1.ThermostatHeatingStatusSet;
import hubitat.zwave.commands.thermostatheatingv1.ThermostatHeatingTimedOffSet;

import java.util.Map;

/** zwave.thermostatHeatingV1: the commands of Z-Wave command class thermostatheatingv1, eg: zwave.thermostatHeatingV1.thermostatHeatingModeGet() */
public abstract class ThermostatHeatingV1 {
    public abstract ThermostatHeatingModeGet thermostatHeatingModeGet();

    public abstract ThermostatHeatingModeGet thermostatHeatingModeGet(Map<String, Object> properties);

    public abstract ThermostatHeatingModeReport thermostatHeatingModeReport();

    public abstract ThermostatHeatingModeReport thermostatHeatingModeReport(Map<String, Object> properties);

    public abstract ThermostatHeatingModeSet thermostatHeatingModeSet();

    public abstract ThermostatHeatingModeSet thermostatHeatingModeSet(Map<String, Object> properties);

    public abstract ThermostatHeatingRelayStatusGet thermostatHeatingRelayStatusGet();

    public abstract ThermostatHeatingRelayStatusGet thermostatHeatingRelayStatusGet(Map<String, Object> properties);

    public abstract ThermostatHeatingRelayStatusReport thermostatHeatingRelayStatusReport();

    public abstract ThermostatHeatingRelayStatusReport thermostatHeatingRelayStatusReport(Map<String, Object> properties);

    public abstract ThermostatHeatingSetpointGet thermostatHeatingSetpointGet();

    public abstract ThermostatHeatingSetpointGet thermostatHeatingSetpointGet(Map<String, Object> properties);

    public abstract ThermostatHeatingSetpointReport thermostatHeatingSetpointReport();

    public abstract ThermostatHeatingSetpointReport thermostatHeatingSetpointReport(Map<String, Object> properties);

    public abstract ThermostatHeatingSetpointSet thermostatHeatingSetpointSet();

    public abstract ThermostatHeatingSetpointSet thermostatHeatingSetpointSet(Map<String, Object> properties);

    public abstract ThermostatHeatingStatusGet thermostatHeatingStatusGet();

    public abstract ThermostatHeatingStatusGet thermostatHeatingStatusGet(Map<String, Object> properties);

    public abstract ThermostatHeatingStatusReport thermostatHeatingStatusReport();

    public abstract ThermostatHeatingStatusReport thermostatHeatingStatusReport(Map<String, Object> properties);

    public abstract ThermostatHeatingStatusSet thermostatHeatingStatusSet();

    public abstract ThermostatHeatingStatusSet thermostatHeatingStatusSet(Map<String, Object> properties);

    public abstract ThermostatHeatingTimedOffSet thermostatHeatingTimedOffSet();

    public abstract ThermostatHeatingTimedOffSet thermostatHeatingTimedOffSet(Map<String, Object> properties);
}
