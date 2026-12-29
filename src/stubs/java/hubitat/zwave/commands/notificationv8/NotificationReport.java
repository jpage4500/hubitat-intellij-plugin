package hubitat.zwave.commands.notificationv8;

import hubitat.zwave.Command;

public class NotificationReport extends Command {
    public Short event;
    public Short eventParametersLength;
    public Short notificationStatus;
    public Short notificationType;
    public Short reserved;
    public Boolean sequence;
    public Short v1AlarmLevel;
    public Short v1AlarmType;
    public static final Short NOTIFICATION_TYPE_ACCESS_CONTROL = 6;
    public static final Short NOTIFICATION_TYPE_APPLIANCE = 12;
    public static final Short NOTIFICATION_TYPE_BURGLAR = 7;
    public static final Short NOTIFICATION_TYPE_CLOCK = 11;
    public static final Short NOTIFICATION_TYPE_CO = 2;
    public static final Short NOTIFICATION_TYPE_CO2 = 3;
    public static final Short NOTIFICATION_TYPE_EMERGENCY = 10;
    public static final Short NOTIFICATION_TYPE_FIRST = 255;
    public static final Short NOTIFICATION_TYPE_GAS_ALARM = 18;
    public static final Short NOTIFICATION_TYPE_HEAT = 4;
    public static final Short NOTIFICATION_TYPE_HOME_HEALTH = 13;
    public static final Short NOTIFICATION_TYPE_HOME_MONITORING = 22;
    public static final Short NOTIFICATION_TYPE_IRRIGATION = 17;
    public static final Short NOTIFICATION_TYPE_LIGHT_SENSOR = 20;
    public static final Short NOTIFICATION_TYPE_PEST_CONTROL = 19;
    public static final Short NOTIFICATION_TYPE_POWER_MANAGEMENT = 8;
    public static final Short NOTIFICATION_TYPE_RESERVED0 = 0;
    public static final Short NOTIFICATION_TYPE_SIREN = 14;
    public static final Short NOTIFICATION_TYPE_SMOKE = 1;
    public static final Short NOTIFICATION_TYPE_SYSTEM = 9;
    public static final Short NOTIFICATION_TYPE_WATER = 5;
    public static final Short NOTIFICATION_TYPE_WATER_QUALITY_MONITORING = 21;
    public static final Short NOTIFICATION_TYPE_WATER_VALVE = 15;
    public static final Short NOTIFICATION_TYPE_WEATHER_ALARM = 16;
}
