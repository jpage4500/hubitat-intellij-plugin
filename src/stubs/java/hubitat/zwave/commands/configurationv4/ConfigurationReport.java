package hubitat.zwave.commands.configurationv4;

import hubitat.zwave.Command;

import java.math.BigInteger;
import java.util.List;

public class ConfigurationReport extends Command {
    public Short parameterNumber;
    public BigInteger scaledConfigurationValue;
    public Short size;
    public List<Short> configurationValue;
}
