package hubitat.zwave.commands.firmwareupdatemdv1;

import hubitat.zwave.Command;

public class FirmwareUpdateMdRequestGet extends Command {
    public Integer checksum;
    public Integer firmwareId;
    public Integer manufacturerId;
}
