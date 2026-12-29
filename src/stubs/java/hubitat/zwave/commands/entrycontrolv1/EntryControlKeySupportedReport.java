package hubitat.zwave.commands.entrycontrolv1;

import hubitat.zwave.Command;

import java.util.List;

public class EntryControlKeySupportedReport extends Command {
    public Short bitMaskLength;
    public List<Short> bitmask;
}
