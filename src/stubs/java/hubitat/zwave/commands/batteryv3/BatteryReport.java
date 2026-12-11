package hubitat.zwave.commands.batteryv3;

import hubitat.zwave.Command;

public class BatteryReport extends Command {
    public Short batteryLevel;
    public Short chargingStatus;
    public Boolean rechargeable;
    public Boolean backupBattery;
    public Boolean overheating;
    public Boolean lowFluid;
    public Short replaceRecharge;
    public Boolean disconnected;
    public Boolean lowTemperatureStatus;
    public static final Short CHARGING_STATUS_DISCHARGING = 0x00;
    public static final Short CHARGING_STATUS_CHARGING = 0x01;
    public static final Short CHARGING_STATUS_MAINTAINING = 0x02;
}
