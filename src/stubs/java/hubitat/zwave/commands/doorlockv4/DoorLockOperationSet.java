package hubitat.zwave.commands.doorlockv4;

import hubitat.zwave.Command;

public class DoorLockOperationSet extends Command {
    public Short doorLockMode;
    public static final Short DOOR_LOCK_MODE_DOOR_SECURED = 255;
    public static final Short DOOR_LOCK_MODE_DOOR_UNSECURED = 0;
    public static final Short DOOR_LOCK_MODE_DOOR_UNSECURED_FOR_INSIDE_DOOR_HANDLES = 16;
    public static final Short DOOR_LOCK_MODE_DOOR_UNSECURED_FOR_INSIDE_DOOR_HANDLES_WITH_TIMEOUT = 17;
    public static final Short DOOR_LOCK_MODE_DOOR_UNSECURED_FOR_OUTSIDE_DOOR_HANDLES = 32;
    public static final Short DOOR_LOCK_MODE_DOOR_UNSECURED_FOR_OUTSIDE_DOOR_HANDLES_WITH_TIMEOUT = 33;
    public static final Short DOOR_LOCK_MODE_DOOR_UNSECURED_WITH_TIMEOUT = 1;
    public static final Short DOOR_LOCK_MODE_DOOR_LOCK_STATE_UNKNOWN = 254;
}
