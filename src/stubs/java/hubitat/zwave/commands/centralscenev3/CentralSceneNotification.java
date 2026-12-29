package hubitat.zwave.commands.centralscenev3;

import hubitat.zwave.Command;

public class CentralSceneNotification extends Command {
    public Short keyAttributes;
    public Short sceneNumber;
    public Short sequenceNumber;
    public Boolean slowRefresh;
    public static final Short KEY_HELD_DOWN = 2;
    public static final Short KEY_PRESSED_1_TIME = 0;
    public static final Short KEY_PRESSED_2_TIMES = 3;
    public static final Short KEY_PRESSED_3_TIMES = 4;
    public static final Short KEY_PRESSED_4_TIMES = 5;
    public static final Short KEY_PRESSED_5_TIMES = 6;
    public static final Short KEY_RELEASED = 1;
}
