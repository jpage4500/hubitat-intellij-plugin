package hubitat.zwave.commands.sensorbinaryv2;

import hubitat.zwave.Command;

public class SensorBinaryReport extends Command {
    public Short sensorType;
    public Short sensorValue;
    public static final Short SENSOR_TYPE_AUX = 9;
    public static final Short SENSOR_TYPE_CO = 3;
    public static final Short SENSOR_TYPE_CO2 = 4;
    public static final Short SENSOR_TYPE_DOOR_WINDOW = 10;
    public static final Short SENSOR_TYPE_FIRST = 255;
    public static final Short SENSOR_TYPE_FREEZE = 7;
    public static final Short SENSOR_TYPE_GENERAL_PURPOSE = 1;
    public static final Short SENSOR_TYPE_GLASS_BREAK = 13;
    public static final Short SENSOR_TYPE_HEAT = 5;
    public static final Short SENSOR_TYPE_MOTION = 12;
    public static final Short SENSOR_TYPE_SMOKE = 2;
    public static final Short SENSOR_TYPE_TAMPER = 8;
    public static final Short SENSOR_TYPE_TILT = 11;
    public static final Short SENSOR_TYPE_WATER = 6;
    public static final Short SENSOR_VALUE_DETECTED_AN_EVENT = 255;
    public static final Short SENSOR_VALUE_IDLE = 0;
}
