package hubitat.zwave.commands.firmwareupdatemdv4;

import hubitat.zwave.Command;

public class FirmwareUpdateMdRequestGet extends Command {
    public Boolean activation;
    public Integer checksum;
    public Integer firmwareId;
    public Short firmwareTarget;
    public Integer fragmentSize;
    public Integer manufacturerId;
}
