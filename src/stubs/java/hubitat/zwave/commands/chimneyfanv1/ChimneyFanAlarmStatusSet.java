package hubitat.zwave.commands.chimneyfanv1;

import hubitat.zwave.Command;

public class ChimneyFanAlarmStatusSet extends Command {
    public Boolean acknowledgeAlarmTemperatureExceeded;
    public Boolean acknowledgeExternalAlarm;
    public Boolean acknowledgeSensorError;
    public Boolean notUsed1;
    public Short notUsed2;
}
