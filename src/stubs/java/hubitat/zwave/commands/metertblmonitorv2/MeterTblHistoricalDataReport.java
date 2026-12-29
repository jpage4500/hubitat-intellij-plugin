package hubitat.zwave.commands.metertblmonitorv2;

import hubitat.zwave.Command;

public class MeterTblHistoricalDataReport extends Command {
    public Integer dataset;
    public Short day;
    public Short hourLocalTime;
    public Short minuteLocalTime;
    public Short month;
    public Boolean operatingStatusIndication;
    public Short rateType;
    public Short reportsToFollow;
    public Short secondLocalTime;
    public Integer year;
}
