package hubitat.zwave.commands.supervisionv1;

import hubitat.zwave.Command;

public class SupervisionReport extends Command {
    public Short duration;
    public Boolean moreStatusUpdates;
    public Short reserved;
    public Short sessionID;
    public Short status;
    public static final Short FAIL = 2;
    public static final Short NO_SUPPORT = 0;
    public static final Short SUCCESS = 255;
    public static final Short WORKING = 1;
}
