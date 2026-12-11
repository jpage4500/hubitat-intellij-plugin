package hubitat.zwave.commands.timev1;

import hubitat.zwave.Command;

public class TimeReport extends Command {
    public Short hourLocalTime;
    public Short minuteLocalTime;
    public Boolean rtcFailure;
    public Short secondLocalTime;
}
