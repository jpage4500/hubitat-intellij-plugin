package hubitat.zwave.commands.hrvcontrolv1;

import hubitat.zwave.Command;

public class HrvControlModeReport extends Command {
    public Short mode;
    public static final Short MODE_DEMAND_AUTOMATIC = 1;
    public static final Short MODE_ENERGY_SAVINGS_MODE = 3;
    public static final Short MODE_MANUAL = 4;
    public static final Short MODE_OFF = 0;
    public static final Short MODE_SCHEDULE = 2;
}
