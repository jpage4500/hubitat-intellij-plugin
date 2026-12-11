package hubitat.zwave.commands.configurationv4;

import hubitat.zwave.Command;

import java.math.BigInteger;

public class ConfigurationPropertiesReport extends Command {
    public Integer parameterNumber;
    public BigInteger minValue;
    public BigInteger maxValue;
    public BigInteger defaultValue;
    public Integer nextParameterNumber;
    public Short size;
    public Short format;
    public Boolean advanced;
    public Boolean noBulkSupport;
    public static final Short FORMAT_SIGNED_INTEGER = 0x00;
    public static final Short FORMAT_UNSIGNED_INTEGER = 0x01;
    public static final Short FORMAT_ENUMERATED = 0x02;
    public static final Short FORMAT_BIT_FIELD = 0x03;
}
