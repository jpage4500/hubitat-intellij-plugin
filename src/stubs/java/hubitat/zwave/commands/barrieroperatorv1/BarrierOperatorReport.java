package hubitat.zwave.commands.barrieroperatorv1;

import hubitat.zwave.Command;

public class BarrierOperatorReport extends Command {
    public Short barrierState;
    public static final Short BARRIER_STATE_CLOSED = 0;
    public static final Short BARRIER_STATE_OPEN = 255;
    public static final Short BARRIER_STATE_UNKNOWN_POSITION_MOVING_TO_CLOSE = 252;
    public static final Short BARRIER_STATE_UNKNOWN_POSITION_MOVING_TO_OPEN = 254;
    public static final Short BARRIER_STATE_UNKNOWN_POSITION_STOPPED = 253;
}
