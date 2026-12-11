package hubitat.zwave.commands.switchcolorv2;

import hubitat.zwave.Command;

public class SwitchColorStartLevelChange extends Command {
    public Boolean ignoreStartLevel;
    public Boolean upDown;
    public Short startLevel;
    public Short colorComponentId;
}
