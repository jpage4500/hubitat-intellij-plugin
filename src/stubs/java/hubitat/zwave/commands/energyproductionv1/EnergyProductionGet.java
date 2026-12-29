package hubitat.zwave.commands.energyproductionv1;

import hubitat.zwave.Command;

public class EnergyProductionGet extends Command {
    public Short parameterNumber;
    public static final Short PARAMETER_NUMBER_ENERGY_PRODUCTION_TODAY = 2;
    public static final Short PARAMETER_NUMBER_INSTANT_ENERGY_PRODUCTION = 0;
    public static final Short PARAMETER_NUMBER_TOTAL_ENERGY_PRODUCTION = 1;
    public static final Short PARAMETER_NUMBER_TOTAL_PRODUCTION_TIME = 3;
}
