package hubitat.zwave.commands.metertblmonitorv1;

import hubitat.zwave.Command;

public class MeterTblStatusSupportedReport extends Command {
    public Short statusEventLogDepth;
    public Integer supportedOperatingStatus;
}
