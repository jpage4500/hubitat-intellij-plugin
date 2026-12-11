package hubitat.zwave.commands.antitheftunlockv1;

import hubitat.zwave.Command;

import java.util.List;

public class AntitheftUnlockSet extends Command {
    public Integer manufacturerID;
    public Integer zwaveAllianceLockingEntityID;
    public Boolean state;
    public Boolean restricted;
    public Short antitheftHintLength;
    public List<Short> antitheftHint;
}
