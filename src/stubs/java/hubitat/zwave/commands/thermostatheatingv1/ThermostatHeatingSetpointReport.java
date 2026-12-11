package hubitat.zwave.commands.thermostatheatingv1;

import hubitat.zwave.Command;

import java.math.BigDecimal;
import java.util.List;

public class ThermostatHeatingSetpointReport extends Command {
    public Short precision;
    public Short scale;
    public BigDecimal scaledValue;
    public Short setpointNr;
    public Short size;
    public List<Short> value;
}
