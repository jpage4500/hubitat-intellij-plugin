package hubitat.zwave.commands.sensormultilevelv6;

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
    public static final Short SENSOR_TYPE_ELECTRICAL_CONDUCTIVITY_V5 = 29;
    public static final Short SENSOR_TYPE_ELECTRICAL_RESISTIVITY_V5 = 28;
    public static final Short SENSOR_TYPE_GENERAL_PURPOSE_VALUE_VERSION_1 = 2;
    public static final Short SENSOR_TYPE_LOUDNESS_V5 = 30;
    public static final Short SENSOR_TYPE_LUMINANCE_VERSION_1 = 3;
    public static final Short SENSOR_TYPE_MOISTURE_V5 = 31;
    public static final Short SENSOR_TYPE_POWER_VERSION_2 = 4;
    public static final Short SENSOR_TYPE_RAIN_RATE_VERSION_2 = 12;
    public static final Short SENSOR_TYPE_RELATIVE_HUMIDITY_VERSION_2 = 5;
    public static final Short SENSOR_TYPE_REPORT_FREQUENCY_V6 = 32;
    public static final Short SENSOR_TYPE_ROTATION_V5 = 22;
    public static final Short SENSOR_TYPE_SEISMIC_INTENSITY_V5 = 25;
    public static final Short SENSOR_TYPE_SEISMIC_MAGNITUDE_V5 = 26;
    public static final Short SENSOR_TYPE_SOIL_TEMPERATURE_V5 = 24;
    public static final Short SENSOR_TYPE_SOLAR_RADIATION_VERSION_2 = 10;
    public static final Short SENSOR_TYPE_TANK_CAPACITY_VERSION_3 = 19;
    public static final Short SENSOR_TYPE_TARGET_TEMPERATURE_V6 = 34;
    public static final Short SENSOR_TYPE_TEMPERATURE_VERSION_1 = 1;
    public static final Short SENSOR_TYPE_TIDE_LEVEL_VERSION_2 = 13;
    public static final Short SENSOR_TYPE_ULTRAVIOLET_V5 = 27;
    public static final Short SENSOR_TYPE_VELOCITY_VERSION_2 = 6;
    public static final Short SENSOR_TYPE_VOLTAGE_VERSION_3 = 15;
    public static final Short SENSOR_TYPE_WATER_TEMPERATURE_V5 = 23;
    public static final Short SENSOR_TYPE_WEIGHT_VERSION_3 = 14;
    public static final Short SENSOR_TYPE__TIME_V6 = 33;
}
