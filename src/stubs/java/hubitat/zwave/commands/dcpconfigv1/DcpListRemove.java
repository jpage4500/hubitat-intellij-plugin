package hubitat.zwave.commands.dcpconfigv1;

import hubitat.zwave.Command;

public class DcpListRemove extends Command {
    public Short day;
    public Short hourLocalTime;
    public Short minuteLocalTime;
    public Short month;
    public Short secondLocalTime;
    public Integer year;
}
