package hubitat.zwave.commands.manufacturerspecificv2;

import hubitat.zwave.Command;

public class DeviceSpecificGet extends Command {
    public Short deviceIdType;
    public static final Short DEVICE_ID_TYPE_FACTORY_DEFAULT = 0;
    public static final Short DEVICE_ID_TYPE_PSEUDO_RANDOM = 2;
    public static final Short DEVICE_ID_TYPE_SERIAL_NUMBER = 1;
}
