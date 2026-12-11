package hubitat.zwave.commands.protectionv2;

import hubitat.zwave.Command;

public class ProtectionSupportedReport extends Command {
    public Boolean exclusiveControl;
    public Integer localProtectionState;
    public Integer rfProtectionState;
    public Boolean timeout;
}
