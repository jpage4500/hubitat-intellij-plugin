package hubitat.zwave.commands.ratetblmonitorv1;

import hubitat.zwave.Command;

public class RateTblHistoricalDataReport extends Command {
    public Integer dataset;
    public Short day;
    public Short hourLocalTime;
    public Short minuteLocalTime;
    public Short month;
    public Short rateParameterSetId;
    public Short reportsToFollow;
    public Short secondLocalTime;
    public Integer year;
}
