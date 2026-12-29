package hubitat.zwave.commands.chimneyfanv1;

import hubitat.zwave.Command;

public class ChimneyFanAlarmStatusReport extends Command {
    public Boolean alarmTemperatureExceeded;
    public Boolean externalAlarm;
    public Short notUsed;
    public Boolean sensorError;
    public Boolean service;
    public Boolean speedChangeEnable;
    public Boolean startTemperatureExceeded;
}
