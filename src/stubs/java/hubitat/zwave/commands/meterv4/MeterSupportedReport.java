package hubitat.zwave.commands.meterv4;

import hubitat.zwave.Command;

import java.util.List;

public class MeterSupportedReport extends Command {
    public Boolean meterReset;
    public Short meterType;
    public Boolean moreScaleTypes;
    public Short rateType;
    public Short scaleSupported;
    public List<Short> scaleSupportedBytes;
}
