package hubitat.zwave.commands.sensoralarmv1;

import hubitat.zwave.Command;

public class SensorAlarmReport extends Command {
    public Integer seconds;
    public Short sensorState;
    public Short sensorType;
    public Short sourceNodeId;
}
