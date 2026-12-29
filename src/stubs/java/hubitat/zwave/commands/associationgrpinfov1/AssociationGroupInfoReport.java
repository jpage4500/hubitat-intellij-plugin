package hubitat.zwave.commands.associationgrpinfov1;

import hubitat.zwave.Command;

import java.util.List;

public class AssociationGroupInfoReport extends Command {
    public Boolean dynamicInfo;
    public Short groupCount;
    public List<Short> groupInfo;
    public Boolean listMode;
}
