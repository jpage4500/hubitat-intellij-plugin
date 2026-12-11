package hubitat.zwave.commands.configurationv4;

import hubitat.zwave.Command;

public class ConfigurationNameReport extends Command {
    public Integer parameterNumber;
    public Short reportsToFollow;
    public String name;
}
