package hubitat.zwave.commands.scheduleentrylockv3;

import hubitat.zwave.Command;

public class ScheduleEntryTypeSupportedReport extends Command {
    public Short numberOfSlotsDailyRepeating;
    public Short numberOfSlotsWeekDay;
    public Short numberOfSlotsYearDay;
}
