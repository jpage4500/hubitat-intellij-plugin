package hubitat.zwave.commands.dmxv1;

import hubitat.zwave.Command;

public class DmxCapabilityReport extends Command {
    public Short channelId;
    public Integer propertyId;
    public Short deviceChannels;
    public Short maxChannels;
}
