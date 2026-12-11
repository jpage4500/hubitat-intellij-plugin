package hubitat.zwave.commands.scheduleentrylockv3;

import hubitat.zwave.Command;

public class ScheduleEntryLockDailyRepeatingReport extends Command {
    public Short durationHour;
    public Short durationMinute;
    public Short scheduleSlotId;
    public Short startHour;
    public Short startMinute;
    public Short userIdentifier;
    public Short weekDayBitmask;
}
