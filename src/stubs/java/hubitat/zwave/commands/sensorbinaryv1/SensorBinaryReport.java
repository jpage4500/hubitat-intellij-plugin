package hubitat.zwave.commands.sensorbinaryv1;

import hubitat.zwave.Command;

public class SensorBinaryReport extends Command {
    public Short sensorValue;
    public static final Short SENSOR_VALUE_DETECTED_AN_EVENT = 255;
    public static final Short SENSOR_VALUE_IDLE = 0;
}
