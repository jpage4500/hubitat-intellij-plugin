package hubitat.zwave.commands.controllerreplicationv1;

import hubitat.zwave.Command;

public class CtrlReplicationTransferGroup extends Command {
    public Short groupId;
    public Short nodeId;
    public Short sequenceNumber;
}
