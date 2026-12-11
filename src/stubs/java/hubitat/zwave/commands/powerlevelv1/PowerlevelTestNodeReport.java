package hubitat.zwave.commands.powerlevelv1;

import hubitat.zwave.Command;

public class PowerlevelTestNodeReport extends Command {
    public Short statusOfOperation;
    public Integer testFrameCount;
    public Short testNodeid;
    public static final Short STATUS_OF_OPERATION_ZW_TEST_FAILED = 0;
    public static final Short STATUS_OF_OPERATION_ZW_TEST_INPROGRESS = 2;
    public static final Short STATUS_OF_OPERATION_ZW_TEST_SUCCES = 1;
}
