package hubitat.zwave.commands.sensormultilevelv2;

import hubitat.zwave.Command;

import java.math.BigDecimal;

public class SensorMultilevelReport extends Command {
    public Short precision;
    public Short scale;
    public BigDecimal scaledSensorValue;
    public Short sensorType;
    public Short size;
    public static final Short SENSOR_TYPE_ATMOSPHERIC_PRESSURE_VERSION_2 = 8;
    public static final Short SENSOR_TYPE_BAROMETRIC_PRESSURE_VERSION_2 = 9;
    public static final Short SENSOR_TYPE_DEW_POINT_VERSION_2 = 11;
    public static final Short SENSOR_TYPE_DIRECTION_VERSION_2 = 7;
    public static final Short SENSOR_TYPE_GENERAL_PURPOSE_VALUE_VERSION_1 = 2;
    public static final Short SENSOR_TYPE_LUMINANCE_VERSION_1 = 3;
    public static final Short SENSOR_TYPE_POWER_VERSION_2 = 4;
    public static final Short SENSOR_TYPE_RAIN_RATE_VERSION_2 = 12;
    public static final Short SENSOR_TYPE_RELATIVE_HUMIDITY_VERSION_2 = 5;
    public static final Short SENSOR_TYPE_SOLAR_RADIATION_VERSION_2 = 10;
    public static final Short SENSOR_TYPE_TEMPERATURE_VERSION_1 = 1;
    public static final Short SENSOR_TYPE_TIDE_LEVEL_VERSION_2 = 13;
    public static final Short SENSOR_TYPE_VELOCITY_VERSION_2 = 6;
}
