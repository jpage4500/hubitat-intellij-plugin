package hubitat.zwave.commands.nodenamingv1;

import hubitat.zwave.Command;

import java.util.List;

public class NodeNamingNodeNameSet extends Command {
    public Short charPresentation;
    public List<Short> nodeName;
}
