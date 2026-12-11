package hubitat.zwave.commands.associationv1;

import hubitat.zwave.Command;

import java.util.List;

public class AssociationReport extends Command {
    public Short groupingIdentifier;
    public Short maxNodesSupported;
    public List<Short> nodeId;
    public Short reportsToFollow;
}
