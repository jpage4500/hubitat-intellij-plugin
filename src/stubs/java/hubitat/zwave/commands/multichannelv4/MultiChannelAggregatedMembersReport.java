package hubitat.zwave.commands.multichannelv4;

import hubitat.zwave.Command;

import java.util.List;

public class MultiChannelAggregatedMembersReport extends Command {
    public Short aggregatedEndPoint;
    public List<Short> aggregatedMembers;
    public Short bitMasks;
}
