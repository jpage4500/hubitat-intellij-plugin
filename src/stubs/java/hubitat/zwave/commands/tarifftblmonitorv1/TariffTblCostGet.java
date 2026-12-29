package hubitat.zwave.commands.tarifftblmonitorv1;

import hubitat.zwave.Command;

public class TariffTblCostGet extends Command {
    public Short rateParameterSetId;
    public Short startDay;
    public Short startHourLocalTime;
    public Short startMinuteLocalTime;
    public Short startMonth;
    public Integer startYear;
    public Short stopDay;
    public Short stopHourLocalTime;
    public Short stopMinuteLocalTime;
    public Short stopMonth;
    public Integer stopYear;
}
