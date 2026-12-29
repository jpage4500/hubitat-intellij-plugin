package hubitat.zwave.commands.simpleavcontrolv1;

import hubitat.zwave.Command;

import java.util.List;

public class SimpleAvControlSet extends Command {
    public List<Short> commands;
    public Integer itemId;
    public Short keyAttributes;
    public Short sequenceNumber;
}
