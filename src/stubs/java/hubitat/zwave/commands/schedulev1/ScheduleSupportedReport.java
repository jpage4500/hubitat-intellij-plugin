package hubitat.zwave.commands.schedulev1;

import hubitat.zwave.Command;

public class ScheduleSupportedReport extends Command {
    public Boolean fallbackSupport;
    public Short numberOfSupportedCc;
    public Short numberOfSupportedScheduleId;
    public Boolean overrideSupport;
    public Short startTimeSupport;
    public Boolean supportEnabledisable;
    public Short supportedOverrideTypes;
}
