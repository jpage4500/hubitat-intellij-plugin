package hubitat.zwave.commands.meterv2;

import hubitat.zwave.Command;

public class MeterSupportedReport extends Command {
    public Boolean meterReset;
    public Short meterType;
    public Short scaleSupported;
}
