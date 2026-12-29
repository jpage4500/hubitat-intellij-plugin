package hubitat.zwave.commands.basicv2;

import hubitat.zwave.Command;

public class BasicReport extends Command {
    public Short duration;
    public Short targetValue;
    public Short value;
}
