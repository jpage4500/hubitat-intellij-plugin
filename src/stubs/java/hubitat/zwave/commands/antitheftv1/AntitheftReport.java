package hubitat.zwave.commands.antitheftv1;

import hubitat.zwave.Command;

import java.util.List;

public class AntitheftReport extends Command {
    public Short antitheftProtectionStatus;
    public Integer manufacturerID;
    public Short numberOfAntitheftHintBytes;
    public List<Short> antitheftHintByte;
}
