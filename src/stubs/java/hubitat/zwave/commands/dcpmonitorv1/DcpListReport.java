package hubitat.zwave.commands.dcpmonitorv1;

import hubitat.zwave.Command;

public class DcpListReport extends Command {
    public Short day;
    public Short dcpId;
    public Short durationHourTime;
    public Short durationMinuteTime;
    public Short durationSecondTime;
    public Short eventPriority;
    public Short hourLocalTime;
    public Short loadShedding;
    public Short minuteLocalTime;
    public Short month;
    public Short numberOfDc;
    public Short randomizationInterval;
    public Short reportsToFollow;
    public Short secondLocalTime;
    public Short startAssociationGroup;
    public Short startDay;
    public Short startHourLocalTime;
    public Short startMinuteLocalTime;
    public Short startMonth;
    public Short startSecondLocalTime;
    public Integer startYear;
    public Short stopAssociationGroup;
    public Integer year;
}
