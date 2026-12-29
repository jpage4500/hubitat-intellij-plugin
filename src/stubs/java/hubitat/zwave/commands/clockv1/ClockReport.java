package hubitat.zwave.commands.clockv1;

import hubitat.zwave.Command;

public class ClockReport extends Command {
    public Short hour;
    public Short minute;
    public Short weekday;
}
