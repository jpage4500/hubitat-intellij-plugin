package hubitat.zwave.commands.controllerreplicationv1;

import hubitat.zwave.Command;

import java.util.List;

public class CtrlReplicationTransferGroupName extends Command {
    public Short groupId;
    public List<Short> groupName;
    public Short sequenceNumber;
}
