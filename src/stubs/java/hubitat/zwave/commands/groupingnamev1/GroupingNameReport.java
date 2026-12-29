package hubitat.zwave.commands.groupingnamev1;

import hubitat.zwave.Command;

import java.util.List;

public class GroupingNameReport extends Command {
    public Short charPresentation;
    public List<Short> grouping;
    public Short groupingIdentifier;
}
