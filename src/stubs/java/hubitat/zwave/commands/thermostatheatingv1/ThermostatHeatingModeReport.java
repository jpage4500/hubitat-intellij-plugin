package hubitat.zwave.commands.thermostatheatingv1;

import hubitat.zwave.Command;

public class ThermostatHeatingModeReport extends Command {
    public Short mode;
    public static final Short MODE_ANTI_FREEZE = 3;
    public static final Short MODE_AUTOMATIC = 6;
    public static final Short MODE_MANUAL = 4;
    public static final Short MODE_MANUAL_TIMED = 7;
    public static final Short MODE_OFF = 0;
    public static final Short MODE_OFF_3_HOURS = 2;
    public static final Short MODE_OFF_TIMED = 1;
    public static final Short MODE_TEMPORARY_MANUAL = 5;
}
