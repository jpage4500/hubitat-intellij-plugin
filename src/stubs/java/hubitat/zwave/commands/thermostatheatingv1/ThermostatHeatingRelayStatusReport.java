package hubitat.zwave.commands.thermostatheatingv1;

import hubitat.zwave.Command;

public class ThermostatHeatingRelayStatusReport extends Command {
    public Short relayStatus;
    public static final Short RELAY_STATUS_OFF = 0;
    public static final Short RELAY_STATUS_ON = 1;
}
