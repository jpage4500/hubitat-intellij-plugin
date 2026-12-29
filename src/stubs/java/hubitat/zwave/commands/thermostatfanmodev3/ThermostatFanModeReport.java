package hubitat.zwave.commands.thermostatfanmodev3;

import hubitat.zwave.Command;

public class ThermostatFanModeReport extends Command {
    public Short fanMode;
    public Boolean off;
    public static final Short FAN_MODE_AUTO_HIGH = 2;
    public static final Short FAN_MODE_AUTO_LOW = 0;
    public static final Short FAN_MODE_AUTO_MEDIUM = 4;
    public static final Short FAN_MODE_CIRCULATION = 6;
    public static final Short FAN_MODE_HIGH = 3;
    public static final Short FAN_MODE_HUMIDITY = 7;
    public static final Short FAN_MODE_LOW = 1;
    public static final Short FAN_MODE_MEDIUM = 5;
}
