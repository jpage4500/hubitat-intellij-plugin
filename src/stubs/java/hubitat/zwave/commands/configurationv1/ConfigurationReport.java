package hubitat.zwave.commands.configurationv1;

import hubitat.zwave.Command;

import java.math.BigInteger;
import java.util.List;

public class ConfigurationReport extends Command {
    public List<Short> configurationValue;
    public Short parameterNumber;
    public BigInteger scaledConfigurationValue;
    public Short size;
}
