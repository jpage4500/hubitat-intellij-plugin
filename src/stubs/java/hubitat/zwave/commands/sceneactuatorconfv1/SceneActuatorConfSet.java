package hubitat.zwave.commands.sceneactuatorconfv1;

import hubitat.zwave.Command;

public class SceneActuatorConfSet extends Command {
    public Short dimmingDuration;
    public Short level;
    public Boolean override;
    public Short sceneId;
}
