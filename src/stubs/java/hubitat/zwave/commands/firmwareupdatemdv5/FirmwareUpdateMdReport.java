package hubitat.zwave.commands.firmwareupdatemdv5;

import hubitat.zwave.Command;

public class FirmwareUpdateMdReport extends Command {
    public Integer checksum;
    public Boolean last;
    public Integer reportNumber;
}
