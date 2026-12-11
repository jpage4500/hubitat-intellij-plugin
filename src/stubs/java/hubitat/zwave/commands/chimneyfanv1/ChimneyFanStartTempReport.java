package hubitat.zwave.commands.chimneyfanv1;

import hubitat.zwave.Command;

import java.math.BigDecimal;
import java.util.List;

public class ChimneyFanStartTempReport extends Command {
    public Short precision;
    public Short scale;
    public BigDecimal scaledValue;
    public Short size;
    public List<Short> value;
}
