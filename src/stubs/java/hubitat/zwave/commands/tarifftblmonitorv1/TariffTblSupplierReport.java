package hubitat.zwave.commands.tarifftblmonitorv1;

import hubitat.zwave.Command;

import java.util.List;

public class TariffTblSupplierReport extends Command {
    public Integer currency;
    public Short day;
    public Short hourLocalTime;
    public Short minuteLocalTime;
    public Short month;
    public Short numberOfSupplierCharacters;
    public Short secondLocalTime;
    public Short standingChargePeriod;
    public Short standingChargePrecision;
    public Integer standingChargeValue;
    public List<Short> supplierCharacter;
    public Integer year;
}
