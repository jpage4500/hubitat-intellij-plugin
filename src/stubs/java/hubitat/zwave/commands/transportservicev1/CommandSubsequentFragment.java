package hubitat.zwave.commands.transportservicev1;

import hubitat.zwave.Command;

public class CommandSubsequentFragment extends Command {
    public Integer checksum;
    public Short datagramOffset1;
    public Short datagramOffset2;
    public Short datagramSize1;
    public Short datagramSize2;
    public Short sequenceNo;
}
