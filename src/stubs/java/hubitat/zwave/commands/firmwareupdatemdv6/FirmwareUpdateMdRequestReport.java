package hubitat.zwave.commands.firmwareupdatemdv6;

import hubitat.zwave.Command;

public class FirmwareUpdateMdRequestReport extends Command {
    public Short status;
    public static final Short INVALID_HARDWARE_VERSION = 4;
    public static final Short STATUS_ANOTHER_TRANSFER_IN_PROGRESS = 5;
    public static final Short STATUS_IINVALID_FRAGMENT_SIZE = 2;
    public static final Short STATUS_INSUFFICIENT_BATTERY_LEVEL = 6;
    public static final Short STATUS_INVALID_COMBINATION = 0;
    public static final Short STATUS_NOT_DOWNLOADABLE = 3;
    public static final Short STATUS_REQUIRES_AUTHENTICATION = 1;
    public static final Short STATUS_VALID_COMBINATION = 255;
}
