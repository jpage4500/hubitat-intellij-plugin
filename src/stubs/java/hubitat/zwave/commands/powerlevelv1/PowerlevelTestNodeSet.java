package hubitat.zwave.commands.powerlevelv1;

import hubitat.zwave.Command;

public class PowerlevelTestNodeSet extends Command {
    public Short powerLevel;
    public Integer testFrameCount;
    public Short testNodeid;
    public static final Short POWER_LEVEL_MINUS1DBM = 1;
    public static final Short POWER_LEVEL_MINUS2DBM = 2;
    public static final Short POWER_LEVEL_MINUS3DBM = 3;
    public static final Short POWER_LEVEL_MINUS4DBM = 4;
    public static final Short POWER_LEVEL_MINUS5DBM = 5;
    public static final Short POWER_LEVEL_MINUS6DBM = 6;
    public static final Short POWER_LEVEL_MINUS7DBM = 7;
    public static final Short POWER_LEVEL_MINUS8DBM = 8;
    public static final Short POWER_LEVEL_MINUS9DBM = 9;
    public static final Short POWER_LEVEL_NORMALPOWER = 0;
}
