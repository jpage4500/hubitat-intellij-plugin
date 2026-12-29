package hubitat.zwave.commands.securitypanelzonesensorv1;

import hubitat.zwave.Command;

public class SecurityPanelZoneSensorTypeReport extends Command {
    public Short sensorNumber;
    public Short zoneNumber;
    public Short zwaveAlarmType;
}
