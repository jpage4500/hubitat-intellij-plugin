package hubitat.zwave.commands.switchmultilevelv2;

import hubitat.zwave.Command;

public class SwitchMultilevelStartLevelChange extends Command {
    public Short dimmingDuration;
    public Boolean ignoreStartLevel;
    public Short startLevel;
    public Boolean upDown;
}
