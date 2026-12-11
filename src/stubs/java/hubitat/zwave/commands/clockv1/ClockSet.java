package hubitat.zwave.commands.clockv1;

import hubitat.zwave.Command;

public class ClockSet extends Command {
    public Short hour;
    public Short minute;
    public Short weekday;
}
