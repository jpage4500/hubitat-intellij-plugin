package hubitat.zwave.commands.switchmultilevelv3;

import hubitat.zwave.Command;

public class SwitchMultilevelStartLevelChange extends Command {
    public Short dimmingDuration;
    public Boolean ignoreStartLevel;
    public Short incDec;
    public Short startLevel;
    public Short stepSize;
    public Boolean upDown;
}
