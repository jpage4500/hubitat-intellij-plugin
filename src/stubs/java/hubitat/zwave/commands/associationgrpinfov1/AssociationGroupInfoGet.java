package hubitat.zwave.commands.associationgrpinfov1;

import hubitat.zwave.Command;

public class AssociationGroupInfoGet extends Command {
    public Short groupingIdentifier;
    public Boolean listMode;
    public Boolean refreshCache;
}
