package hubitat.zwave.commands.multichannelv4;

import hubitat.zwave.Command;

public class MultiChannelEndPointReport extends Command {
    public Short aggregatedEndPoints;
    public Boolean dynamic;
    public Short endPoints;
    public Boolean identical;
}
