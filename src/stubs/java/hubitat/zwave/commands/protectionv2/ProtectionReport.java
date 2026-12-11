package hubitat.zwave.commands.protectionv2;

import hubitat.zwave.Command;

public class ProtectionReport extends Command {
    public Short localProtectionState;
    public Short protectionState;
    public Short rfProtectionState;
    public static final Short PROTECTION_STATE_NO_OPERATION_POSSIBLE = 2;
    public static final Short PROTECTION_STATE_PROTECTION_BY_SEQUENCE = 1;
    public static final Short PROTECTION_STATE_UNPROTECTED = 0;
}
