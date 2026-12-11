package hubitat.zwave.commands.securitypanelzonesensorv1;

import hubitat.zwave.Command;

public class SecurityPanelZoneSensorStateReport extends Command {
    public Short eventParameters;
    public Short sensorNumber;
    public Short zoneNumber;
    public Short zwaveAlarmEvent;
    public Short zwaveAlarmType;
}
