package hubitat.zwave.commands.associationgrpinfov3;

import hubitat.zwave.Command;

public class AssociationGroupInfoGet extends Command {
    public Short groupingIdentifier;
    public Boolean listMode;
    public Boolean refreshCache;
}
