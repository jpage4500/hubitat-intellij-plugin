package hubitat.zwave.commands.scheduleentrylockv3;

import hubitat.zwave.Command;

public class ScheduleEntryLockWeekDayReport extends Command {
    public Short dayOfWeek;
    public Short scheduleSlotId;
    public Short startHour;
    public Short startMinute;
    public Short stopHour;
    public Short stopMinute;
    public Short userIdentifier;
}
