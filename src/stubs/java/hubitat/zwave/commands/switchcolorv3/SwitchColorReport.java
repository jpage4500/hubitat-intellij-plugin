package hubitat.zwave.commands.switchcolorv3;

import hubitat.zwave.Command;

public class SwitchColorReport extends Command {
    public String colorComponent;
    public Short colorComponentId;
    public Short dimmingDuration;
    public Short targetValue;
    public Short value;
}
