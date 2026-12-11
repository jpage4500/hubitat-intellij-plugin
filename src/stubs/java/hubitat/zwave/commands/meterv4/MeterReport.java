package hubitat.zwave.commands.meterv4;

import hubitat.zwave.Command;

import java.math.BigDecimal;

public class MeterReport extends Command {
    public Integer deltaTime;
    public Short meterType;
    public Short precision;
    public Short rateType;
    public Short scale;
    public Short scale2;
    public BigDecimal scaledMeterValue;
    public BigDecimal scaledPreviousMeterValue;
    public Short size;
    public static final Short METER_TYPE_ELECTRIC_METER = 1;
    public static final Short METER_TYPE_GAS_METER = 2;
    public static final Short METER_TYPE_WATER_METER = 3;
}
