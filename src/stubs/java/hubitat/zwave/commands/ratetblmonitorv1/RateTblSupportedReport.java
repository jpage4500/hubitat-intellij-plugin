package hubitat.zwave.commands.ratetblmonitorv1;

import hubitat.zwave.Command;

public class RateTblSupportedReport extends Command {
    public Integer parameterSetSupportedBitMask;
    public Short ratesSupported;
}
