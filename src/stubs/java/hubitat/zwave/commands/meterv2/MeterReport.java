package hubitat.zwave.commands.meterv2;

import hubitat.zwave.Command;

import java.math.BigDecimal;
import java.util.List;

public class MeterReport extends Command {
    public Integer deltaTime;
    public Short meterType;
    public Short precision;
    public List<Short> previousMeterValue;
    public Short rateType;
    public Short scale;
    public BigDecimal scaledMeterValue;
    public BigDecimal scaledPreviousMeterValue;
    public Short size;
    public static final Short METER_TYPE_ELECTRIC_METER = 1;
    public static final Short METER_TYPE_GAS_METER = 2;
    public static final Short METER_TYPE_WATER_METER = 3;
}
