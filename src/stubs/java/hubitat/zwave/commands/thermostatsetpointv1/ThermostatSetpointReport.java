package hubitat.zwave.commands.thermostatsetpointv1;

import hubitat.zwave.Command;

import java.math.BigDecimal;
import java.util.List;

public class ThermostatSetpointReport extends Command {
    public Short precision;
    public Short scale;
    public BigDecimal scaledValue;
    public Short setpointType;
    public Short size;
    public List<Short> value;
    public static final Short SETPOINT_TYPE_AUTO_CHANGEOVER = 10;
    public static final Short SETPOINT_TYPE_COOLING_1 = 2;
    public static final Short SETPOINT_TYPE_DRY_AIR = 8;
    public static final Short SETPOINT_TYPE_FURNACE = 7;
    public static final Short SETPOINT_TYPE_HEATING_1 = 1;
    public static final Short SETPOINT_TYPE_MOIST_AIR = 9;
    public static final Short SETPOINT_TYPE_NOT_SUPPORTED = 0;
    public static final Short SETPOINT_TYPE_NOT_SUPPORTED1 = 3;
    public static final Short SETPOINT_TYPE_NOT_SUPPORTED2 = 4;
    public static final Short SETPOINT_TYPE_NOT_SUPPORTED3 = 5;
    public static final Short SETPOINT_TYPE_NOT_SUPPORTED4 = 6;
}
