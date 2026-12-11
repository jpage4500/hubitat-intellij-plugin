package hubitat.zwave.commands.silencealarmv1;

import hubitat.zwave.Command;

import java.util.List;

public class SensorAlarmSet extends Command {
    public List<Short> bitMask;
    public Short mode;
    public Short numberOfBitMasks;
    public Integer seconds;
}
