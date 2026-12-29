package hubitat.zwave.commands.scheduleentrylockv3;

import hubitat.zwave.Command;

public class ScheduleEntryLockDailyRepeatingSet extends Command {
    public Short durationHour;
    public Short durationMinute;
    public Short scheduleSlotId;
    public Short setAction;
    public Short startHour;
    public Short startMinute;
    public Short userIdentifier;
    public Short weekDayBitmask;
}
