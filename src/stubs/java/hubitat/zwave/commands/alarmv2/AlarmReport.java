package hubitat.zwave.commands.alarmv2;

import hubitat.zwave.Command;

import java.util.List;

public class AlarmReport extends Command {
    public Short alarmLevel;
    public Short alarmType;
    public List<Short> eventParameter;
    public Short numberOfEventParameters;
    public Short zensorNetSourceNodeId;
    public Short zwaveAlarmEvent;
    public Short zwaveAlarmStatus;
    public Short zwaveAlarmType;
    public static final Short ZWAVE_ALARM_TYPE_ACCESS_CONTROL = 6;
    public static final Short ZWAVE_ALARM_TYPE_BURGLAR = 7;
    public static final Short ZWAVE_ALARM_TYPE_CLOCK = 11;
    public static final Short ZWAVE_ALARM_TYPE_CO = 2;
    public static final Short ZWAVE_ALARM_TYPE_CO2 = 3;
    public static final Short ZWAVE_ALARM_TYPE_EMERGENCY = 10;
    public static final Short ZWAVE_ALARM_TYPE_FIRST = 255;
    public static final Short ZWAVE_ALARM_TYPE_HEAT = 4;
    public static final Short ZWAVE_ALARM_TYPE_POWER_MANAGEMENT = 8;
    public static final Short ZWAVE_ALARM_TYPE_RESERVED0 = 0;
    public static final Short ZWAVE_ALARM_TYPE_SMOKE = 1;
    public static final Short ZWAVE_ALARM_TYPE_SYSTEM = 9;
    public static final Short ZWAVE_ALARM_TYPE_WATER = 5;
}
