package hubitat.zwave.commands.firmwareupdatemdv1;

import hubitat.zwave.Command;

import java.util.List;

public class FirmwareUpdateMdReport extends Command {
    public List<Short> data;
    public Boolean last;
    public Integer reportNumber;
}
