package hubitat.zwave.commands.applicationstatusv1;

import hubitat.zwave.Command;

public class ApplicationBusy extends Command {
    public Short status;
    public Short waitTime;
    public static final Short STATUS_REQUEST_QUEUED_EXECUTED_LATER = 2;
    public static final Short STATUS_TRY_AGAIN_IN_WAIT_TIME_SECONDS = 1;
    public static final Short STATUS_TRY_AGAIN_LATER = 0;
}
