package hubitat.zwave.commands.firmwareupdatemdv6;

import hubitat.zwave.Command;

public class FirmwareUpdateMdStatusReport extends Command {
    public Short status;
    public static final Short INVALID_HARDWARE_VERSION = 4;
    public static final Short STATUS_ANOTHER_TRANSFER_IN_PROGRESS = 5;
    public static final Short STATUS_IINVALID_FRAGMENT_SIZE = 2;
    public static final Short STATUS_INSUFFICIENT_BATTERY_LEVEL = 6;
    public static final Short STATUS_NOT_DOWNLOADABLE = 3;
    public static final Short STATUS_SUCCESSFULLY = 255;
    public static final Short STATUS_UNABLE_TO_RECEIVE = 1;
    public static final Short STATUS_UNABLE_TO_RECEIVE_WITHOUT_CHECKSUM_ERROR = 0;
}
