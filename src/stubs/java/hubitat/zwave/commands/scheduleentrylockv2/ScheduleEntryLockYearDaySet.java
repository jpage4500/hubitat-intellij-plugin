package hubitat.zwave.commands.scheduleentrylockv2;

import hubitat.zwave.Command;

public class ScheduleEntryLockYearDaySet extends Command {
    public Short scheduleSlotId;
    public Short setAction;
    public Short startDay;
    public Short startHour;
    public Short startMinute;
    public Short startMonth;
    public Short startYear;
    public Short stopDay;
    public Short stopHour;
    public Short stopMinute;
    public Short stopMonth;
    public Short stopYear;
    public Short userIdentifier;
}
