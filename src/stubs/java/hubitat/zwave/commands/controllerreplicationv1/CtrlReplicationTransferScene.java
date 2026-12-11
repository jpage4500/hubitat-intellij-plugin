package hubitat.zwave.commands.controllerreplicationv1;

import hubitat.zwave.Command;

public class CtrlReplicationTransferScene extends Command {
    public Short level;
    public Short nodeId;
    public Short sceneId;
    public Short sequenceNumber;
}
