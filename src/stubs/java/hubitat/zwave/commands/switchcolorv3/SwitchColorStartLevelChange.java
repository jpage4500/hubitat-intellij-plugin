package hubitat.zwave.commands.switchcolorv3;

import hubitat.zwave.Command;

public class SwitchColorStartLevelChange extends Command {
    public Boolean ignoreStartLevel;
    public Short startLevel;
    public Short colorComponentId;
    public Short dimmingDuration;
}
