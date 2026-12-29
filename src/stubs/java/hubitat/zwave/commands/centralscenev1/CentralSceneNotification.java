package hubitat.zwave.commands.centralscenev1;

import hubitat.zwave.Command;

public class CentralSceneNotification extends Command {
    public Short keyAttributes;
    public Short sceneNumber;
    public Short sequenceNumber;
    public static final Short KEY_HELD_DOWN = 2;
    public static final Short KEY_PRESSED_1_TIME = 0;
    public static final Short KEY_RELEASED = 1;
}
