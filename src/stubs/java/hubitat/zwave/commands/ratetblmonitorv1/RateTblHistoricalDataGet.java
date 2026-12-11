package hubitat.zwave.commands.ratetblmonitorv1;

import hubitat.zwave.Command;

public class RateTblHistoricalDataGet extends Command {
    public Integer datasetRequested;
    public Short maximumReports;
    public Short rateParameterSetId;
    public Short startDay;
    public Short startHourLocalTime;
    public Short startMinuteLocalTime;
    public Short startMonth;
    public Short startSecondLocalTime;
    public Integer startYear;
    public Short stopDay;
    public Short stopHourLocalTime;
    public Short stopMinuteLocalTime;
    public Short stopMonth;
    public Short stopSecondLocalTime;
    public Integer stopYear;
}
