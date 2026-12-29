package hubitat.zwave.commands.hrvstatusv1;

import hubitat.zwave.Command;

public class HrvStatusSupportedReport extends Command {
    public Boolean dischargeAirTemperature;
    public Boolean exhaustAirTemperature;
    public Boolean outdoorAirTemperature;
    public Boolean relativeHumidityInRoom;
    public Boolean remainingFilterLife;
    public Boolean roomTemperature;
    public Boolean supplyAirTemperature;
}
