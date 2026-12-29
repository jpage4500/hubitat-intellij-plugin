package hubitat.zwave.commands.multichannelv3;

import hubitat.zwave.Command;

import java.util.List;

public class MultiChannelCapabilityReport extends Command {
    public List<Short> commandClass;
    public Boolean dynamic;
    public Short endPoint;
    public Short genericDeviceClass;
    public Short specificDeviceClass;
}
