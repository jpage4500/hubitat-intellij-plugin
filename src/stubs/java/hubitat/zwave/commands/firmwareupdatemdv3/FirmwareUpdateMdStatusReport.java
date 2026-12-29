package hubitat.zwave.commands.firmwareupdatemdv3;

import hubitat.zwave.Command;

public class FirmwareUpdateMdStatusReport extends Command {
    public Short status;
    public static final Short STATUS_IINVALID_FRAGMENT_SIZE = 2;
    public static final Short STATUS_NOT_DOWNLOADABLE = 3;
    public static final Short STATUS_SUCCESSFULLY = 255;
    public static final Short STATUS_UNABLE_TO_RECEIVE = 1;
    public static final Short STATUS_UNABLE_TO_RECEIVE_WITHOUT_CHECKSUM_ERROR = 0;
}
