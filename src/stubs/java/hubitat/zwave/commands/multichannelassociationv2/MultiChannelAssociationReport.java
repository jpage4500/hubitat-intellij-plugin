package hubitat.zwave.commands.multichannelassociationv2;

import hubitat.zwave.Command;

import java.util.List;

public class MultiChannelAssociationReport extends Command {
    public Short groupingIdentifier;
    public Short maxNodesSupported;
    public List<Short> multiChannelNodeIds;
    public List<Short> nodeId;
    public Short reportsToFollow;
}
