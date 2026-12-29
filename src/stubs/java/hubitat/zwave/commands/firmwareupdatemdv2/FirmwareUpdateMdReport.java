package hubitat.zwave.commands.firmwareupdatemdv2;

import hubitat.zwave.Command;

import java.util.List;

public class FirmwareUpdateMdReport extends Command {
    public Integer checksum;
    public List<Short> data;
    public Boolean last;
    public Integer reportNumber;
}
