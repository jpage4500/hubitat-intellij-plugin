package hubitat.zwave.commands.thermostatfanmodev1;

import hubitat.zwave.Command;

public class ThermostatFanModeReport extends Command {
    public Short fanMode;
    public static final Short FAN_MODE_AUTO_HIGH = 2;
    public static final Short FAN_MODE_AUTO_LOW = 0;
    public static final Short FAN_MODE_HIGH = 3;
    public static final Short FAN_MODE_LOW = 1;
}
