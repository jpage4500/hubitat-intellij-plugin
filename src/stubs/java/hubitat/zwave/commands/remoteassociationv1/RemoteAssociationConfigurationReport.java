package hubitat.zwave.commands.remoteassociationv1;

import hubitat.zwave.Command;

public class RemoteAssociationConfigurationReport extends Command {
    public Short localGroupingIdentifier;
    public Short remoteGroupingIdentifier;
    public Short remoteNodeid;
}
