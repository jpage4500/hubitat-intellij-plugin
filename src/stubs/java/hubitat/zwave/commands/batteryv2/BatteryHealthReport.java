package hubitat.zwave.commands.batteryv2;

import hubitat.zwave.Command;

import java.math.BigDecimal;
import java.util.List;

public class BatteryHealthReport extends Command {
    public Short maximumCapacity;
    public Short precision;
    public Short scale;
    public Short size;
    public List<Short> batteryTemperature;
    public BigDecimal scaledBatteryTemperature;
}
