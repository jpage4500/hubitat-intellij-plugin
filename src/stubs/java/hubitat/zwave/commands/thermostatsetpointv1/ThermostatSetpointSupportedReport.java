package hubitat.zwave.commands.thermostatsetpointv1;

import hubitat.zwave.Command;

public class ThermostatSetpointSupportedReport extends Command {
    public Boolean autoChangeover;
    public Boolean cooling;
    public Boolean dryAir;
    public Boolean furnace;
    public Boolean heating;
    public Boolean moistAir;
    public Boolean none;
}
