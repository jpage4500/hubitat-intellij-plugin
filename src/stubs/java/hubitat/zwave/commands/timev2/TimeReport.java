package hubitat.zwave.commands.timev2;

import hubitat.zwave.Command;

public class TimeReport extends Command {
    public Short hourLocalTime;
    public Short minuteLocalTime;
    public Boolean rtcFailure;
    public Short secondLocalTime;
}
