package hubitat.zwave.commands.firmwareupdatemdv4;

import hubitat.zwave.Command;

public class FirmwareMdReport extends Command {
    public Integer checksum;
    public Integer firmwareId;
    public Boolean firmwareUpgradable;
    public Integer manufacturerId;
    public Integer maxFragmentSize;
    public Short numberOfTargets;
}
