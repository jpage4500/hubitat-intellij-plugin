package hubitat.zwave.commands.schedulev1;

import hubitat.zwave.Command;

public class ScheduleStateReport extends Command {
    public Short activeId1;
    public Short activeId2;
    public Short activeId3;
    public Short activeIdN;
    public Short numberOfSupportedScheduleId;
    public Boolean override;
    public Short reportsToFollow;
}
