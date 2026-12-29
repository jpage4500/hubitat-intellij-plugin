package hubitat.zwave.commands.securitypanelzonesensorv1;

import hubitat.zwave.Command;

public class CommandClassSecurityPanelZoneSensorInstalledReport extends Command {
    public Short numberOfSensors;
    public Short zoneNumber;
}
