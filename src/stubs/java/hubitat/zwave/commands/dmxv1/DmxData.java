package hubitat.zwave.commands.dmxv1;

import hubitat.zwave.Command;

import java.util.List;

public class DmxData extends Command {
    public Short source;
    public List<Short> dmxChannel;
    public Short page;
    public Short sequenceNo;
}
