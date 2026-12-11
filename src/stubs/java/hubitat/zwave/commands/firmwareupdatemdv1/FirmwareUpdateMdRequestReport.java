package hubitat.zwave.commands.firmwareupdatemdv1;

import hubitat.zwave.Command;

public class FirmwareUpdateMdRequestReport extends Command {
    public Short status;
    public static final Short STATUS_INVALID_COMBINATION = 0;
    public static final Short STATUS_REQUIRES_AUTHENTICATION = 1;
    public static final Short STATUS_VALID_COMBINATION = 255;
}
