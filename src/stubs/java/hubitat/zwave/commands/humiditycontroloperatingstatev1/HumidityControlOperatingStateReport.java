package hubitat.zwave.commands.humiditycontroloperatingstatev1;

import hubitat.zwave.Command;

public class HumidityControlOperatingStateReport extends Command {
    public Short operatingState;
    public static final Short OPERATING_STATE_IDLE = 0x00;
    public static final Short OPERATING_STATE_HUMIDIFYING = 0x01;
    public static final Short OPERATING_STATE_DEHUMIDIFYING = 0x02;
}
