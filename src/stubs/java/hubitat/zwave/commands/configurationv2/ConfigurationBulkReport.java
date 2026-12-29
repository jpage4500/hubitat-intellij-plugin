package hubitat.zwave.commands.configurationv2;

import hubitat.zwave.Command;

import java.math.BigInteger;
import java.util.List;

public class ConfigurationBulkReport extends Command {
    public Boolean defaultValue;
    public Boolean handshake;
    public Short numberOfParameters;
    public Integer parameterOffset;
    public Short reportsToFollow;
    public Short size;
    public List<Short> configurationValues;
    public List<BigInteger> scaledConfigurationValues;
}
