package hubitat.zwave.commands.barrieroperatorv1;

import hubitat.zwave.Command;

public class BarrierOperatorSet extends Command {
    public Short requestedBarrierState;
    public static final Short REQUESTED_BARRIER_STATE_CLOSE = 0;
    public static final Short REQUESTED_BARRIER_STATE_OPEN = 255;
}
