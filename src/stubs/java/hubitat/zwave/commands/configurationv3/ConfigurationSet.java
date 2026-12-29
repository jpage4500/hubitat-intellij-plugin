package hubitat.zwave.commands.configurationv3;

import hubitat.zwave.Command;

import java.math.BigInteger;
import java.util.List;

public class ConfigurationSet extends Command {
    public Boolean defaultValue;
    public Short parameterNumber;
    public Short size;
    public List<Short> configurationValue;
    public BigInteger scaledConfigurationValue;
}
