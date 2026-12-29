package hubitat.zwave.commands.configurationv4;

import hubitat.zwave.Command;

import java.math.BigInteger;
import java.util.List;

public class ConfigurationBulkSet extends Command {
    public Boolean defaultValue;
    public Boolean handshake;
    public Short numberOfParameters;
    public Integer parameterOffset;
    public Short size;
    public List<Short> configurationValues;
    public List<BigInteger> scaledConfigurationValues;
}
