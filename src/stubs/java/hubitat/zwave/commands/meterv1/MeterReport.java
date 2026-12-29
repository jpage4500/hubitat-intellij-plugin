package hubitat.zwave.commands.meterv1;

import hubitat.zwave.Command;

import java.math.BigDecimal;
import java.util.List;

public class MeterReport extends Command {
    public Short meterType;
    public List<Short> meterValue;
    public Short precision;
    public Short scale;
    public BigDecimal scaledMeterValue;
    public Short size;
    public static final Short METER_TYPE_ELECTRIC_METER = 1;
    public static final Short METER_TYPE_GAS_METER = 2;
    public static final Short METER_TYPE_WATER_METER = 3;
}
