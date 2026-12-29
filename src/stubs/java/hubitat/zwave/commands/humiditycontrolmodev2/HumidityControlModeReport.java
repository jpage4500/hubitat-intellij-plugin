package hubitat.zwave.commands.humiditycontrolmodev2;

import hubitat.zwave.Command;

public class HumidityControlModeReport extends Command {
    public Short mode;
    public static final Short MODE_OFF = 0x00;
    public static final Short MODE_HUMIDIFY = 0x01;
    public static final Short MODE_DEHUMIDIFY = 0x02;
    public static final Short MODE_AUTO = 0x03;
}
