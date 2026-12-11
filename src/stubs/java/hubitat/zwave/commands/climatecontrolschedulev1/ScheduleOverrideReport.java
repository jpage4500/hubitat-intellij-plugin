package hubitat.zwave.commands.climatecontrolschedulev1;

import hubitat.zwave.Command;

public class ScheduleOverrideReport extends Command {
    public Short overrideState;
    public Short overrideType;
    public static final Short OVERRIDE_STATE_NO_OVERRIDE = 0;
    public static final Short OVERRIDE_STATE_PERMANENT_OVERRIDE = 2;
    public static final Short OVERRIDE_STATE_RESERVED3 = 3;
    public static final Short OVERRIDE_STATE_TEMPORARY_OVERRIDE = 1;
}
