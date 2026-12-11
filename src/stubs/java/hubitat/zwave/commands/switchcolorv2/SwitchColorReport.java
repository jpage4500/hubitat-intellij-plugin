package hubitat.zwave.commands.switchcolorv2;

import hubitat.zwave.Command;

public class SwitchColorReport extends Command {
    public String colorComponent;
    public Short colorComponentId;
    public Short value;
}
