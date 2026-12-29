package hubitat.zwave.commands.multichannelassociationv4;

import hubitat.zwave.Command;

public class MultiChannelAssociationReport extends Command {
    public Short groupingIdentifier;
    public Short maxNodesSupported;
    public Short reportsToFollow;
}
