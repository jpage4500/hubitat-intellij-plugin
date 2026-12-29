package hubitat.zwave.commands.sensormultilevelv1;

import hubitat.zwave.Command;

import java.math.BigDecimal;
import java.util.List;

public class SensorMultilevelReport extends Command {
    public Short precision;
    public Short scale;
    public BigDecimal scaledSensorValue;
    public Short sensorType;
    public List<Short> sensorValue;
    public Short size;
    public static final Short SENSOR_TYPE_GENERAL_PURPOSE_VALUE_VERSION_1 = 2;
    public static final Short SENSOR_TYPE_LUMINANCE_VERSION_1 = 3;
    public static final Short SENSOR_TYPE_TEMPERATURE_VERSION_1 = 1;
}
