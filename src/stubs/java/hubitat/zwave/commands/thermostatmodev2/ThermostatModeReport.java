package hubitat.zwave.commands.thermostatmodev2;

import hubitat.zwave.Command;

public class ThermostatModeReport extends Command {
    public Short mode;
    public static final Short MODE_AUTO = 3;
    public static final Short MODE_AUTO_CHANGEOVER = 10;
    public static final Short MODE_AUXILIARY_HEAT = 4;
    public static final Short MODE_AWAY = 13;
    public static final Short MODE_COOL = 2;
    public static final Short MODE_DRY_AIR = 8;
    public static final Short MODE_ENERGY_SAVE_COOL = 12;
    public static final Short MODE_ENERGY_SAVE_HEAT = 11;
    public static final Short MODE_FAN_ONLY = 6;
    public static final Short MODE_FURNACE = 7;
    public static final Short MODE_HEAT = 1;
    public static final Short MODE_MOIST_AIR = 9;
    public static final Short MODE_OFF = 0;
    public static final Short MODE_RESUME = 5;
}
