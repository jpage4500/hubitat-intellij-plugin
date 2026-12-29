package hubitat.zwave.commands.tarifftblmonitorv1;

import hubitat.zwave.Command;

public class TariffTblReport extends Command {
    public Short rateParameterSetId;
    public Short tariffPrecision;
    public Integer tariffValue;
}
