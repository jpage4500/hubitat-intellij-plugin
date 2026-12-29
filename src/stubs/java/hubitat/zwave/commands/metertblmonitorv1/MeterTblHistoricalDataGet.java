package hubitat.zwave.commands.metertblmonitorv1;

import hubitat.zwave.Command;

public class MeterTblHistoricalDataGet extends Command {
    public Integer historicalDatasetRequested;
    public Short maximumReports;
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
