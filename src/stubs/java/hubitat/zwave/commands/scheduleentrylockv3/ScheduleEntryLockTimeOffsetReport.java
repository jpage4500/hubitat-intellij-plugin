package hubitat.zwave.commands.scheduleentrylockv3;

import hubitat.zwave.Command;

public class ScheduleEntryLockTimeOffsetReport extends Command {
    public Short hourTzo;
    public Short minuteOffsetDst;
    public Short minuteTzo;
    public Short signOffsetDst;
    public Short signTzo;
}
