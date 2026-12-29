package hubitat.zwave.commands.chimneyfanv1;

import hubitat.zwave.Command;

import java.math.BigDecimal;
import java.util.List;

public class ChimneyFanStatusReport extends Command {
    public Short STATE_BOOST;
    public Short STATE_CHIMNEY_FIRE;
    public Short STATE_EXHAUST;
    public Short STATE_EXTERNAL_ALARM;
    public Short STATE_OFF;
    public Short STATE_RELOAD;
    public Short STATE_SENSOR_FAILURE;
    public Short STATE_SERVICE;
    public Short STATE_STOP;
    public Short STATE_VENTING;
    public Short STATE_VENTING_EX;
    public Boolean alarmTemperatureExceeded;
    public Boolean externalAlarm;
    public Short notUsed;
    public Short precision;
    public Short scale;
    public BigDecimal scaledValue;
    public Boolean sensorError;
    public Boolean service;
    public Short size;
    public Short speed;
    public Boolean speedChangeEnable;
    public Boolean startTemperatureExceeded;
    public Short state;
    public List<Short> value;
}
