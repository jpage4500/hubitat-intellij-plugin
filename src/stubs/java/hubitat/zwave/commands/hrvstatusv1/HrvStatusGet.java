package hubitat.zwave.commands.hrvstatusv1;

import hubitat.zwave.Command;

public class HrvStatusGet extends Command {
    public Short statusParameter;
    public static final Short STATUS_PARAMETER_DISCHARGE_AIR_TEMPERATURE = 3;
    public static final Short STATUS_PARAMETER_EXHAUST_AIR_TEMPERATURE = 2;
    public static final Short STATUS_PARAMETER_OUTDOOR_AIR_TEMPERATURE = 0;
    public static final Short STATUS_PARAMETER_RELATIVE_HUMIDITY_IN_ROOM = 5;
    public static final Short STATUS_PARAMETER_REMAINING_FILTER_LIFE = 6;
    public static final Short STATUS_PARAMETER_ROOM_TEMPERATURE = 4;
    public static final Short STATUS_PARAMETER_SUPPLY_AIR_TEMPERATURE = 1;
}
