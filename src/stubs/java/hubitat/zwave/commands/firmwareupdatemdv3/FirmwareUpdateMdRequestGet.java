package hubitat.zwave.commands.firmwareupdatemdv3;

import hubitat.zwave.Command;

public class FirmwareUpdateMdRequestGet extends Command {
    public Integer checksum;
    public Integer firmwareId;
    public Short firmwareTarget;
    public Integer fragmentSize;
    public Integer manufacturerId;
}
