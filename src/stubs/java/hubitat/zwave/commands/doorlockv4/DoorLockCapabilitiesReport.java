package hubitat.zwave.commands.doorlockv4;

import hubitat.zwave.Command;

import java.util.List;

public class DoorLockCapabilitiesReport extends Command {
    public Short supportedDoorLockModeListLength;
    public List<Short> supportedDoorLockModes;
    public Short supportedDoorComponents;
    public Short supportedOperationTypeBitMaskLength;
    public Boolean operationTypeConstantOperation;
    public Boolean operationTypeTimedOperation;
    public Short supportedOutsideHandleModes;
    public Short supportedInsideHandleModes;
    public Boolean BTBS;
    public Boolean TAS;
    public Boolean HRS;
    public Boolean ARS;
}
