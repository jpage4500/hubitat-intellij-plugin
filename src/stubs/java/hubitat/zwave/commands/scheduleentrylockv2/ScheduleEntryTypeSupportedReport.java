package hubitat.zwave.commands.scheduleentrylockv2;

import hubitat.zwave.Command;

public class ScheduleEntryTypeSupportedReport extends Command {
    public Short numberOfSlotsWeekDay;
    public Short numberOfSlotsYearDay;
}
