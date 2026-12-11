package hubitat.zwave.commands.hrvstatusv1;

import hubitat.zwave.Command;

import java.math.BigDecimal;
import java.util.List;

public class HrvStatusReport extends Command {
    public Short precision;
    public Short scale;
    public BigDecimal scaledValue;
    public Short size;
    public Short statusParameter;
    public List<Short> value;
    public static final Short STATUS_PARAMETER_DISCHARGE_AIR_TEMPERATURE = 3;
    public static final Short STATUS_PARAMETER_EXHAUST_AIR_TEMPERATURE = 2;
    public static final Short STATUS_PARAMETER_OUTDOOR_AIR_TEMPERATURE = 0;
    public static final Short STATUS_PARAMETER_RELATIVE_HUMIDITY_IN_ROOM = 5;
    public static final Short STATUS_PARAMETER_REMAINING_FILTER_LIFE = 6;
    public static final Short STATUS_PARAMETER_ROOM_TEMPERATURE = 4;
    public static final Short STATUS_PARAMETER_SUPPLY_AIR_TEMPERATURE = 1;
}
