package hubitat.zwave.commands.timeparametersv1;

import hubitat.zwave.Command;

public class TimeParametersReport extends Command {
    public Short day;
    public Short hourUtc;
    public Short minuteUtc;
    public Short month;
    public Short secondUtc;
    public Integer year;
}
