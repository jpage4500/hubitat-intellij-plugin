package hubitat.zwave.commands.multiinstancev1;

import hubitat.zwave.Command;

import java.util.List;
import java.util.Map;

public class MultiInstanceCmdEncap extends Command {
    public Short command;
    public Short commandClass;
    public Short instance;
    public List<Short> parameter;

    /** the command inside, parsed with these command class versions: [0x20: 1, 0x25: 1] */
    public Command encapsulatedCommand(Map<Integer, Integer> commandClassVersions) {
        return null;
    }

    public Command encapsulatedCommand() {
        return null;
    }

    /** wraps a command in this one */
    public MultiInstanceCmdEncap encapsulate(Command command) {
        return this;
    }
}
