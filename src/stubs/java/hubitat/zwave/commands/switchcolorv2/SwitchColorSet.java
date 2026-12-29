package hubitat.zwave.commands.switchcolorv2;

import hubitat.zwave.Command;

import java.util.Map;

public class SwitchColorSet extends Command {
    public Short colorComponentCount;
    public Map<String, Object> colorComponents;
    public Short dimmingDuration;
}
