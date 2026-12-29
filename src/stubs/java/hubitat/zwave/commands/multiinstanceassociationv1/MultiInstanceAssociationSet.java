package hubitat.zwave.commands.multiinstanceassociationv1;

import hubitat.zwave.Command;

import java.util.List;

public class MultiInstanceAssociationSet extends Command {
    public Short groupingIdentifier;
    public List<Short> nodeId;
}
