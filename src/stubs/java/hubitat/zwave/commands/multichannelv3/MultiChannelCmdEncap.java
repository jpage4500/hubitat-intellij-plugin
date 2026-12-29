package hubitat.zwave.commands.multichannelv3;

import hubitat.zwave.Command;

import java.util.List;
import java.util.Map;

public class MultiChannelCmdEncap extends Command {
    public Boolean bitAddress;
    public Short command;
    public Short commandClass;
    public Short destinationEndPoint;
    public List<Short> parameter;
    public Boolean res01;
    public Short sourceEndPoint;

    /** the command inside, parsed with these command class versions: [0x20: 1, 0x25: 1] */
    public Command encapsulatedCommand(Map<Integer, Integer> commandClassVersions) {
        return null;
    }

    public Command encapsulatedCommand() {
        return null;
    }

    /** wraps a command in this one */
    public MultiChannelCmdEncap encapsulate(Command command) {
        return this;
    }
}
