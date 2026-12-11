package hubitat.zwave.commands.switchtogglemultilevelv1;

import hubitat.zwave.Command;

public class SwitchToggleMultilevelStartLevelChange extends Command {
    public Boolean ignoreStartLevel;
    public Boolean rollOver;
    public Short startLevel;
}
