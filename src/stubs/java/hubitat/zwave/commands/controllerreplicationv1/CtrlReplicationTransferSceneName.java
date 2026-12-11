package hubitat.zwave.commands.controllerreplicationv1;

import hubitat.zwave.Command;

import java.util.List;

public class CtrlReplicationTransferSceneName extends Command {
    public Short sceneId;
    public List<Short> sceneName;
    public Short sequenceNumber;
}
