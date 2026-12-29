package hubitat.zwave.commands.thermostatheatingv1;

import hubitat.zwave.Command;

public class ThermostatHeatingStatusReport extends Command {
    public Short status;
    public static final Short STATUS_COOLING = 1;
    public static final Short STATUS_HEATING = 0;
}
