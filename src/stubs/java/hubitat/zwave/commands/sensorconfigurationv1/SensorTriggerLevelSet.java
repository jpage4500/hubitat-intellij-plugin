package hubitat.zwave.commands.sensorconfigurationv1;

import hubitat.zwave.Command;

import java.math.BigDecimal;
import java.util.List;

public class SensorTriggerLevelSet extends Command {
    public Boolean current;
    public Boolean defaultValue;
    public Short precision;
    public Short scale;
    public BigDecimal scaledTriggerValue;
    public Short sensorType;
    public Short size;
    public List<Short> triggerValue;
}
