package hubitat.zwave.commands.tariffconfigv1;

import hubitat.zwave.Command;

public class TariffTblSet extends Command {
    public Short rateParameterSetId;
    public Short tariffPrecision;
    public Integer tariffValue;
}
