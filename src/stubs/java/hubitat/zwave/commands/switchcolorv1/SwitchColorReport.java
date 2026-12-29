package hubitat.zwave.commands.switchcolorv1;

import hubitat.zwave.Command;

public class SwitchColorReport extends Command {
    public String colorComponent;
    public Short colorComponentId;
    public Short value;
}
