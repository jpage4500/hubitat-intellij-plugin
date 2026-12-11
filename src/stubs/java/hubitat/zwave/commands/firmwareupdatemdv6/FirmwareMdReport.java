package hubitat.zwave.commands.firmwareupdatemdv6;

import hubitat.zwave.Command;

import java.util.List;

public class FirmwareMdReport extends Command {
    public Boolean cc;
    public Integer checksum;
    public Integer firmwareId;
    public List<Short> firmwareIds;
    public Boolean firmwareUpgradable;
    public Short hardwareVersion;
    public Integer manufacturerId;
    public Integer maxFragmentSize;
    public Short numberOfTargets;
}
