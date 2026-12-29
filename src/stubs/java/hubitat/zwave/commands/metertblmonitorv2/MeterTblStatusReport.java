package hubitat.zwave.commands.metertblmonitorv2;

import hubitat.zwave.Command;

public class MeterTblStatusReport extends Command {
    public Integer currentOperatingStatus;
    public Short reportsToFollow;
}
