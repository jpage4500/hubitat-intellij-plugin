package hubitat.zwave.commands.securityv1;

import hubitat.zwave.Command;

import java.util.List;

public class SecurityCommandsSupportedReport extends Command {
    public List<Short> commandClassControl;
    public List<Short> commandClassSupport;
    public Short reportsToFollow;
}
