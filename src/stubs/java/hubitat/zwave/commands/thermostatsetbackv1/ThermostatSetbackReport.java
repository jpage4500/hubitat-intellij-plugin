package hubitat.zwave.commands.thermostatsetbackv1;

import hubitat.zwave.Command;

public class ThermostatSetbackReport extends Command {
    public Short setbackState;
    public Short setbackType;
    public static final Short SETBACK_TYPE_NO_OVERRIDE = 0;
    public static final Short SETBACK_TYPE_PERMANENT_OVERRIDE = 2;
    public static final Short SETBACK_TYPE_RESERVED3 = 3;
    public static final Short SETBACK_TYPE_TEMPORARY_OVERRIDE = 1;
}
