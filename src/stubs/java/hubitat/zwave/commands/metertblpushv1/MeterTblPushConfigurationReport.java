package hubitat.zwave.commands.metertblpushv1;

import hubitat.zwave.Command;

public class MeterTblPushConfigurationReport extends Command {
    public Short intervalDays;
    public Short intervalHours;
    public Short intervalMinutes;
    public Short intervalMonths;
    public Short operatingStatusPushMode;
    public Boolean ps;
    public Integer pushDataset;
    public Short pushNodeId;
}
