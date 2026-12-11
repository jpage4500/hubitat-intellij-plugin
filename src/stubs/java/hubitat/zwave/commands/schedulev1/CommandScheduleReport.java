package hubitat.zwave.commands.schedulev1;

import hubitat.zwave.Command;

public class CommandScheduleReport extends Command {
    public Short activeId;
    public Integer durationByte;
    public Short durationType;
    public Short numberOfCmdToFollow;
    public Short reportsToFollow;
    public Boolean res51;
    public Short scheduleId;
    public Short startDayOfMonth;
    public Short startHour;
    public Short startMinute;
    public Short startMonth;
    public Short startWeekday;
    public Short startYear;
    public Short userIdentifier;
}
