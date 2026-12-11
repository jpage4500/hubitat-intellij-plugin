package hubitat.zwave.commands.firmwareupdatemdv5;

import hubitat.zwave.Command;

public class FirmwareUpdateMdRequestReport extends Command {
    public Short status;
    public static final Short INVALID_HARDWARE_VERSION = 4;
    public static final Short STATUS_IINVALID_FRAGMENT_SIZE = 2;
    public static final Short STATUS_INVALID_COMBINATION = 0;
    public static final Short STATUS_NOT_DOWNLOADABLE = 3;
    public static final Short STATUS_REQUIRES_AUTHENTICATION = 1;
    public static final Short STATUS_VALID_COMBINATION = 255;
}
