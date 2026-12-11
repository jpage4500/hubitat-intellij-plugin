package hubitat.zwave.commands.meterv3;

import hubitat.zwave.Command;

public class MeterSupportedReport extends Command {
    public Boolean meterReset;
    public Short meterType;
    public Short scaleSupported;
}
