package hubitat.zwave.commands.multiinstanceassociationv1;

import hubitat.zwave.Command;

import java.util.List;

public class MultiInstanceAssociationReport extends Command {
    public Short groupingIdentifier;
    public Short maxNodesSupported;
    public List<Short> nodeId;
    public Short reportsToFollow;
}
