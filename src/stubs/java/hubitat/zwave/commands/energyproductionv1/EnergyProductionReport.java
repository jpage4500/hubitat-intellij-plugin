package hubitat.zwave.commands.energyproductionv1;

import hubitat.zwave.Command;

import java.math.BigDecimal;
import java.util.List;

public class EnergyProductionReport extends Command {
    public Short parameterNumber;
    public Short precision;
    public Short scale;
    public BigDecimal scaledValue;
    public Short size;
    public List<Short> value;
    public static final Short PARAMETER_NUMBER_ENERGY_PRODUCTION_TODAY = 2;
    public static final Short PARAMETER_NUMBER_INSTANT_ENERGY_PRODUCTION = 0;
    public static final Short PARAMETER_NUMBER_TOTAL_ENERGY_PRODUCTION = 1;
    public static final Short PARAMETER_NUMBER_TOTAL_PRODUCTION_TIME = 3;
}
