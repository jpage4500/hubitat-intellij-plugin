package hubitat.zwave.commands.associationcommandconfigurationv1;

import hubitat.zwave.Command;

import java.util.List;

public class CommandConfigurationReport extends Command {
    public List<Short> commandByte;
    public Short commandClassIdentifier;
    public Short commandIdentifier;
    public Short commandLength;
    public Boolean first;
    public Short groupingIdentifier;
    public Short nodeId;
    public Short reportsToFollow;
}
