package hubitat.zwave.commands.chimneyfanv1;

import hubitat.zwave.Command;

import java.util.List;

public class ChimneyFanSetupReport extends Command {
    public Short MODE_OFF;
    public Short MODE_ON;
    public List<Short> alarmTemperatureValue;
    public Short boostTime;
    public Short minSpeed;
    public Short mode;
    public Short precision1;
    public Short precision2;
    public Short precision3;
    public Short scale1;
    public Short scale2;
    public Short scale3;
    public Short size1;
    public Short size2;
    public Short size3;
    public List<Short> startTemperature;
    public List<Short> stopTemperature;
    public Short stopTime;
}
