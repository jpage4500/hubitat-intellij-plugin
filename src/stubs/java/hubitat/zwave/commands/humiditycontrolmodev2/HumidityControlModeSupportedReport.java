package hubitat.zwave.commands.humiditycontrolmodev2;

import hubitat.zwave.Command;

public class HumidityControlModeSupportedReport extends Command {
    public Boolean modeOff;
    public Boolean modeHumidify;
    public Boolean modeDehumidify;
    public Boolean modeAuto;
}
