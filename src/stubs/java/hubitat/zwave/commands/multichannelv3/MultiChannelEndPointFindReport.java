package hubitat.zwave.commands.multichannelv3;

import hubitat.zwave.Command;

import java.util.List;

public class MultiChannelEndPointFindReport extends Command {
    public List<Short> endPoints;
    public Short genericDeviceClass;
    public Short reportsToFollow;
    public Short specificDeviceClass;
}
