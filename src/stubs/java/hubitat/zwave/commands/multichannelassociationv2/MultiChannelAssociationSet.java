package hubitat.zwave.commands.multichannelassociationv2;

import hubitat.zwave.Command;

import java.util.List;

public class MultiChannelAssociationSet extends Command {
    public Short groupingIdentifier;
    public List<Short> multiChannelNodeIds;
    public List<Short> nodeId;
}
