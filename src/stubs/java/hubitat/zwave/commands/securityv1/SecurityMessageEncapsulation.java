package hubitat.zwave.commands.securityv1;

import hubitat.zwave.Command;

import java.util.List;
import java.util.Map;

public class SecurityMessageEncapsulation extends Command {
    public List<Short> commandByte;
    public Short commandClassIdentifier;
    public Short commandIdentifier;
    public Boolean secondFrame;
    public Short sequenceCounter;
    public Boolean sequenced;

    /** the command inside, parsed with these command class versions: [0x20: 1, 0x25: 1] */
    public Command encapsulatedCommand(Map<Integer, Integer> commandClassVersions) {
        return null;
    }

    public Command encapsulatedCommand() {
        return null;
    }

    /** wraps a command in this one */
    public SecurityMessageEncapsulation encapsulate(Command command) {
        return this;
    }
}
