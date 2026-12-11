package hubitat.zwave.commands.basictariffinfov1;

import hubitat.zwave.Command;

public class BasicTariffInfoReport extends Command {
    public Boolean dual;
    public Short e1CurrentRateInUse;
    public Integer e1RateConsumptionRegister;
    public Short e1TimeForNextRateHours;
    public Short e1TimeForNextRateMinutes;
    public Short e1TimeForNextRateSeconds;
    public Short e2CurrentRateInUse;
    public Integer e2RateConsumptionRegister;
    public Short totalNoImportRates;
}
