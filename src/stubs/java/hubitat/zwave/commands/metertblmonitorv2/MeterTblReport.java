package hubitat.zwave.commands.metertblmonitorv2;

import hubitat.zwave.Command;

public class MeterTblReport extends Command {
    public Integer dataHistorySupported;
    public Integer datasetHistorySupported;
    public Integer datasetSupported;
    public Short meterType;
    public Short payMeter;
    public Short rateType;
    public static final Short PAY_METER_CREDITMETER = 1;
    public static final Short PAY_METER_PREPAYMENT_METER = 2;
    public static final Short PAY_METER_PREPAYMENT_METER_DEBT = 3;
    public static final Short PAY_METER_RESERVED0 = 0;
}
