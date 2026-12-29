package hubitat.zwave.commands.associationgrpinfov1;

import hubitat.zwave.Command;

import java.util.List;

public class AssociationGroupNameReport extends Command {
    public Short groupingIdentifier;
    public Short lengthOfName;
    public List<Short> name;
}
