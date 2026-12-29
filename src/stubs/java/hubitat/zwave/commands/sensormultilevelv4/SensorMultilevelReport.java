package hubitat.zwave.commands.sensormultilevelv4;

import hubitat.zwave.Command;

import java.math.BigDecimal;

public class SensorMultilevelReport extends Command {
    public Short precision;
    public Short scale;
    public BigDecimal scaledSensorValue;
    public Short sensorType;
    public Short size;
    public static final Short SENSOR_TYPE_AIR_FLOW_VERSION_3 = 18;
    public static final Short SENSOR_TYPE_ANGLE_POSITION_VERSION_4 = 21;
    public static final Short SENSOR_TYPE_ATMOSPHERIC_PRESSURE_VERSION_2 = 8;
    public static final Short SENSOR_TYPE_BAROMETRIC_PRESSURE_VERSION_2 = 9;
    public static final Short SENSOR_TYPE_CO2_LEVEL_VERSION_3 = 17;
    public static final Short SENSOR_TYPE_CURRENT_VERSION_3 = 16;
    public static final Short SENSOR_TYPE_DEW_POINT_VERSION_2 = 11;
    public static final Short SENSOR_TYPE_DIRECTION_VERSION_2 = 7;
    public static final Short SENSOR_TYPE_DISTANCE_VERSION_3 = 20;
    public static final Short SENSOR_TYPE_GENERAL_PURPOSE_VALUE_VERSION_1 = 2;
    public static final Short SENSOR_TYPE_LUMINANCE_VERSION_1 = 3;
    public static final Short SENSOR_TYPE_POWER_VERSION_2 = 4;
    public static final Short SENSOR_TYPE_RAIN_RATE_VERSION_2 = 12;
    public static final Short SENSOR_TYPE_RELATIVE_HUMIDITY_VERSION_2 = 5;
    public static final Short SENSOR_TYPE_SOLAR_RADIATION_VERSION_2 = 10;
    public static final Short SENSOR_TYPE_TANK_CAPACITY_VERSION_3 = 19;
    public static final Short SENSOR_TYPE_TEMPERATURE_VERSION_1 = 1;
    public static final Short SENSOR_TYPE_TIDE_LEVEL_VERSION_2 = 13;
    public static final Short SENSOR_TYPE_VELOCITY_VERSION_2 = 6;
    public static final Short SENSOR_TYPE_VOLTAGE_VERSION_3 = 15;
    public static final Short SENSOR_TYPE_WEIGHT_VERSION_3 = 14;
}
