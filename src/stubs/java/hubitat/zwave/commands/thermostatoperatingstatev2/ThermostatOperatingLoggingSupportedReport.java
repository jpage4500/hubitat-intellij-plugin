package hubitat.zwave.commands.thermostatoperatingstatev2;

import hubitat.zwave.Command;

public class ThermostatOperatingLoggingSupportedReport extends Command {
    public Boolean auxHeating;
    public Boolean cooling;
    public Boolean fanOnly;
    public Boolean heating;
    public Boolean idle;
    public Boolean pendingCool;
    public Boolean pendingHeat;
    public Boolean secondStageCooling;
    public Boolean secondStageHeating;
    public Boolean venteconomizer;
}
