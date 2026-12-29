package hubitat.zwave.commands.thermostatoperatingstatev2;

import hubitat.zwave.Command;

public class ThermostatOperatingStateReport extends Command {
    public Short operatingState;
    public static final Short OPERATING_STATE_2ND_STAGE_COOLING = 9;
    public static final Short OPERATING_STATE_2ND_STAGE_HEATING = 8;
    public static final Short OPERATING_STATE_AUX_HEATING = 7;
    public static final Short OPERATING_STATE_COOLING = 2;
    public static final Short OPERATING_STATE_FAN_ONLY = 3;
    public static final Short OPERATING_STATE_HEATING = 1;
    public static final Short OPERATING_STATE_IDLE = 0;
    public static final Short OPERATING_STATE_PENDING_COOL = 5;
    public static final Short OPERATING_STATE_PENDING_HEAT = 4;
    public static final Short OPERATING_STATE_VENT_ECONOMIZER = 6;
}
