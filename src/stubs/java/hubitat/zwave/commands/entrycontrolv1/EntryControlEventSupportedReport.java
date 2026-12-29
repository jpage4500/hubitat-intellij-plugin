package hubitat.zwave.commands.entrycontrolv1;

import hubitat.zwave.Command;

import java.util.List;

public class EntryControlEventSupportedReport extends Command {
    public List<Short> dataTypeSupportedBitMask;
    public List<Short> eventTypeSupportedBitMask;
    public Integer keyCachedSizeMax;
    public Integer keyCachedTimeoutMax;
}
