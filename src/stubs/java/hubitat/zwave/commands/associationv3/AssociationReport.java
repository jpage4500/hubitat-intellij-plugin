package hubitat.zwave.commands.associationv3;

import hubitat.zwave.Command;

public class AssociationReport extends Command {
    public Short groupingIdentifier;
    public Short maxNodesSupported;
    public Short reportsToFollow;
}
