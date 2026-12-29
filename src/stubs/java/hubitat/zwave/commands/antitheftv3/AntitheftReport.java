package hubitat.zwave.commands.antitheftv3;

import hubitat.zwave.Command;

import java.util.List;

public class AntitheftReport extends Command {
    public Short antitheftProtectionStatus;
    public Integer manufacturerID;
    public Short numberOfAntitheftHintBytes;
    public List<Short> antitheftHintByte;
    public Integer zwaveAllianceLockingEntityID;
    public static final Short STATUS_DISABLED = 1;
    public static final Short STATUS_ENABLED = 2;
    public static final Short STATUS_NOT_FULLY_ENABLED = 3;
}
