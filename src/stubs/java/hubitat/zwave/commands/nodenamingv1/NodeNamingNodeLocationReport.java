package hubitat.zwave.commands.nodenamingv1;

import hubitat.zwave.Command;

import java.util.List;

public class NodeNamingNodeLocationReport extends Command {
    public Short charPresentation;
    public List<Short> nodeLocation;
}
