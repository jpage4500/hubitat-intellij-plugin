package hubitat.zwave.commands.sensorconfigurationv1;

import hubitat.zwave.Command;

import java.math.BigDecimal;
import java.util.List;

public class SensorTriggerLevelReport extends Command {
    public Short precision;
    public Short scale;
    public BigDecimal scaledTriggerValue;
    public Short sensorType;
    public Short size;
    public List<Short> triggerValue;
}
