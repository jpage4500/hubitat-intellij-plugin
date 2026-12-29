package hubitat.zwave.commands.meterv5;

import hubitat.zwave.Command;

public class MeterSupportedReport extends Command {
    public Boolean meterReset;
    public Short meterType;
    public Boolean moreScaleTypes;
    public Short rateType;
    public Short scaleSupported;
}
