package hubitat.zwave.commands.securityv1;

import hubitat.zwave.Command;

import java.util.List;

public class SecurityMessageEncapsulationNonceGet extends Command {
    public List<Short> commandByte;
    public Short commandClassIdentifier;
    public Short commandIdentifier;
    public List<Short> initializationVector;
    public List<Short> messageAuthenticationCode;
    public Short receiversNonceIdentifier;
    public Boolean secondFrame;
    public Short sequenceCounter;
    public Boolean sequenced;
}
