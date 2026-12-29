package hubitat.zwave.commands.doorlockv4;

import hubitat.zwave.Command;

public class DoorLockConfigurationReport extends Command {
    public Short insideDoorHandlesState;
    public Short lockTimeoutMinutes;
    public Short lockTimeoutSeconds;
    public Short operationType;
    public Short outsideDoorHandlesState;
    public Integer autoRelockTime;
    public Integer holdAndReleaseTime;
    public Boolean TA;
    public Boolean BTB;
    public static final Short OPERATION_TYPE_CONSTANT_OPERATION = 1;
    public static final Short OPERATION_TYPE_TIMED_OPERATION = 2;
}
