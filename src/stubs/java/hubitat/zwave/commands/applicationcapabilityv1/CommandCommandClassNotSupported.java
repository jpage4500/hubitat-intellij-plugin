package hubitat.zwave.commands.applicationcapabilityv1;

import hubitat.zwave.Command;

public class CommandCommandClassNotSupported extends Command {
    public Boolean dynamic;
    public Short offendingCommand;
    public Short offendingCommandClass;
}
