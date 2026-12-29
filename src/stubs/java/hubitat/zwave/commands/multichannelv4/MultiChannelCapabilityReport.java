package hubitat.zwave.commands.multichannelv4;

import hubitat.zwave.Command;

public class MultiChannelCapabilityReport extends Command {
    public Boolean dynamic;
    public Short endPoint;
    public Short genericDeviceClass;
    public Short specificDeviceClass;
}
