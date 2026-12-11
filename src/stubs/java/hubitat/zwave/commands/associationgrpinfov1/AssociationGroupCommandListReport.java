package hubitat.zwave.commands.associationgrpinfov1;

import hubitat.zwave.Command;

import java.util.List;

public class AssociationGroupCommandListReport extends Command {
    public List<Short> command;
    public Short groupingIdentifier;
    public Short listLength;
}
