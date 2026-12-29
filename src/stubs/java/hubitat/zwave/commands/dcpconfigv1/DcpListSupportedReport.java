package hubitat.zwave.commands.dcpconfigv1;

import hubitat.zwave.Command;

public class DcpListSupportedReport extends Command {
    public Short dcpListSize;
    public Short freeDcpListEntries;
}
