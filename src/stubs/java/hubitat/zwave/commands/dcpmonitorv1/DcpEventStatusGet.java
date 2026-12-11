package hubitat.zwave.commands.dcpmonitorv1;

import hubitat.zwave.Command;

public class DcpEventStatusGet extends Command {
    public Short day;
    public Short hourLocalTime;
    public Short minuteLocalTime;
    public Short month;
    public Short secondLocalTime;
    public Integer year;
}
