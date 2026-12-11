package hubitat.zwave.commands.usercodev1;

import hubitat.zwave.Command;

public class UserCodeReport extends Command {
    public String userCode;
    public Short userIdStatus;
    public Short userIdentifier;
    public static final Short USER_ID_STATUS_AVAILABLE_NOT_SET = 0;
    public static final Short USER_ID_STATUS_OCCUPIED = 1;
    public static final Short USER_ID_STATUS_RESERVED_BY_ADMINISTRATOR = 2;
    public static final Short USER_ID_STATUS_STATUS_NOT_AVAILABLE = 254;
}
