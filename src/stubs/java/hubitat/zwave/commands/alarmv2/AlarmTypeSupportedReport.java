package hubitat.zwave.commands.alarmv2;

import hubitat.zwave.Command;

public class AlarmTypeSupportedReport extends Command {
    public Boolean accessControl;
    public Boolean burglar;
    public Boolean clock;
    public Boolean co;
    public Boolean co2;
    public Boolean emergency;
    public Boolean heat;
    public Short numberOfBitMasks;
    public Boolean powerManagement;
    public Boolean smoke;
    public Boolean system;
    public Boolean v1Alarm;
    public Boolean water;
}
