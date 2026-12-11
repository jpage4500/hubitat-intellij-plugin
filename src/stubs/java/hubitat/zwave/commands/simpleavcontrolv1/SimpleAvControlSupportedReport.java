package hubitat.zwave.commands.simpleavcontrolv1;

import hubitat.zwave.Command;

import java.util.List;

public class SimpleAvControlSupportedReport extends Command {
    public List<Short> bitMasks;
    public Short reportNo;
}
