package hubitat.zwave.commands.sceneactuatorconfv1;

import hubitat.zwave.Command;

public class SceneActuatorConfReport extends Command {
    public Short dimmingDuration;
    public Short level;
    public Short sceneId;
}
