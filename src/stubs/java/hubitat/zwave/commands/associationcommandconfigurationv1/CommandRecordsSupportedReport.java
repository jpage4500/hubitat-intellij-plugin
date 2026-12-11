package hubitat.zwave.commands.associationcommandconfigurationv1;

import hubitat.zwave.Command;

public class CommandRecordsSupportedReport extends Command {
    public Boolean confCmd;
    public Integer freeCommandRecords;
    public Short maxCommandLength;
    public Integer maxCommandRecords;
    public Boolean vc;
}
