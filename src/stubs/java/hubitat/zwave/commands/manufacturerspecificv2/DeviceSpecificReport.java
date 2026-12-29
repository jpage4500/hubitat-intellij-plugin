package hubitat.zwave.commands.manufacturerspecificv2;

import hubitat.zwave.Command;

import java.util.List;

public class DeviceSpecificReport extends Command {
    public List<Short> deviceIdData;
    public Short deviceIdDataFormat;
    public Short deviceIdDataLengthIndicator;
    public Short deviceIdType;
    public static final Short DEVICE_ID_DATA_FORMAT_BINARY = 1;
    public static final Short DEVICE_ID_DATA_FORMAT_UTF8 = 0;
    public static final Short DEVICE_ID_TYPE_FACTORY_DEFAULT = 0;
    public static final Short DEVICE_ID_TYPE_PSEUDO_RANDOM = 2;
    public static final Short DEVICE_ID_TYPE_SERIAL_NUMBER = 1;
}
