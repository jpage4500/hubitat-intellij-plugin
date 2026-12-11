package hubitat.zwave.commands.associationgrpinfov2;

import hubitat.zwave.Command;

public class AssociationGroupInfoGet extends Command {
    public Short groupingIdentifier;
    public Boolean listMode;
    public Boolean refreshCache;
}
