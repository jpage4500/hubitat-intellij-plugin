package hubitat.zwave.commands.metertblmonitorv1;

import hubitat.zwave.Command;

public class MeterTblStatusReport extends Command {
    public Integer currentOperatingStatus;
    public Short reportsToFollow;
}
