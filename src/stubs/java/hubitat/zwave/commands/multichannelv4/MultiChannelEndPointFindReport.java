package hubitat.zwave.commands.multichannelv4;

import hubitat.zwave.Command;

public class MultiChannelEndPointFindReport extends Command {
    public Short genericDeviceClass;
    public Short reportsToFollow;
    public Short specificDeviceClass;
}
