package hubitat.zwave.commands.indicatorv2;

import hubitat.zwave.Command;

public class IndicatorSupportedReport extends Command {
    public Boolean binary;
    public Short bitMaskLength;
    public Short indicatorId;
    public Boolean lowPower;
    public Boolean multiLevel;
    public Short nextIndicatorId;
    public Boolean togglingCycles;
    public Boolean togglingPeriods;
    public static final Short INDICATOR_TYPE_ARMED = 1;
    public static final Short INDICATOR_TYPE_ARMED_ZONE_1 = 32;
    public static final Short INDICATOR_TYPE_ARMED_ZONE_2 = 33;
    public static final Short INDICATOR_TYPE_ARMED_ZONE_3 = 34;
    public static final Short INDICATOR_TYPE_ARMED_ZONE_4 = 35;
    public static final Short INDICATOR_TYPE_ARMED_ZONE_5 = 36;
    public static final Short INDICATOR_TYPE_ARMED_ZONE_6 = 37;
    public static final Short INDICATOR_TYPE_BACKLIGHT_COMMANDS = 66;
    public static final Short INDICATOR_TYPE_BACKLIGHT_DIGITS = 65;
    public static final Short INDICATOR_TYPE_BACKLIGHT_LCD = 48;
    public static final Short INDICATOR_TYPE_BACKLIGHT_LETTERS = 64;
    public static final Short INDICATOR_TYPE_BUSY = 5;
    public static final Short INDICATOR_TYPE_BUZZER = 240;
    public static final Short INDICATOR_TYPE_CODE_ACCEPTED = 8;
    public static final Short INDICATOR_TYPE_CODE_REJECTED = 9;
    public static final Short INDICATOR_TYPE_DISARMED = 2;
    public static final Short INDICATOR_TYPE_ENTER_ID = 6;
    public static final Short INDICATOR_TYPE_ENTER_PIN = 7;
    public static final Short INDICATOR_TYPE_FAULT = 4;
    public static final Short INDICATOR_TYPE_INDICATION_BUTTON_1 = 67;
    public static final Short INDICATOR_TYPE_INDICATION_BUTTON_10 = 76;
    public static final Short INDICATOR_TYPE_INDICATION_BUTTON_11 = 77;
    public static final Short INDICATOR_TYPE_INDICATION_BUTTON_12 = 78;
    public static final Short INDICATOR_TYPE_INDICATION_BUTTON_2 = 68;
    public static final Short INDICATOR_TYPE_INDICATION_BUTTON_3 = 69;
    public static final Short INDICATOR_TYPE_INDICATION_BUTTON_4 = 70;
    public static final Short INDICATOR_TYPE_INDICATION_BUTTON_5 = 71;
    public static final Short INDICATOR_TYPE_INDICATION_BUTTON_6 = 72;
    public static final Short INDICATOR_TYPE_INDICATION_BUTTON_7 = 73;
    public static final Short INDICATOR_TYPE_INDICATION_BUTTON_8 = 74;
    public static final Short INDICATOR_TYPE_INDICATION_BUTTON_9 = 75;
    public static final Short INDICATOR_TYPE_READY = 3;
    public static final Short INDICATOR_TYPE_RESERVED = 0;
}
