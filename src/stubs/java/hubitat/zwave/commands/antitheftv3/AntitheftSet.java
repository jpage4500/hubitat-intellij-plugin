package hubitat.zwave.commands.antitheftv3;

import hubitat.zwave.Command;

import java.util.List;

public class AntitheftSet extends Command {
    public Short enable;
    public Short numberOfMagicCodeBytes;
    public List<Short> magicCode;
    public Integer manufacturerID;
    public Short numberOfAntitheftHintBytes;
    public List<Short> antitheftHintByte;
    public Integer zwaveAllianceLockingEntityID;
}
