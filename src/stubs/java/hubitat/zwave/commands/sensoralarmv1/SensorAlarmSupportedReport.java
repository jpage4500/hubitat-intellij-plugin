package hubitat.zwave.commands.sensoralarmv1;

import hubitat.zwave.Command;

import java.util.List;

public class SensorAlarmSupportedReport extends Command {
    public List<Short> bitMask;
    public Short numberOfBitMasks;
}
