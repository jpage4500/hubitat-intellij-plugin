package hubitat.zwave.commands.protectionv1;

import hubitat.zwave.Command;

public class ProtectionReport extends Command {
    public Short protectionState;
    public static final Short PROTECTION_STATE_NO_OPERATION_POSSIBLE = 2;
    public static final Short PROTECTION_STATE_PROTECTION_BY_SEQUENCE = 1;
    public static final Short PROTECTION_STATE_UNPROTECTED = 0;
}
