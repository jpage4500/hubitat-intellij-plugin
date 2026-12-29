package hubitat.zwave.commands.switchcolorv1;

import hubitat.zwave.Command;

import java.util.Map;

public class SwitchColorSet extends Command {
    public Short colorComponentCount;
    public Map<String, Object> colorComponents;
}
