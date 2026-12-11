package hubitat.zwave.commands.entrycontrolv1;

import hubitat.zwave.Command;

import java.util.List;

public class EntryControlNotification extends Command {
    public Short sequenceNumber;
    public Short dataType;
    public Short eventType;
    public List<Short> eventData;
    public static final Short DATA_TYPE_NA = 0x00;
    public static final Short DATA_TYPE_RAW = 0x01;
    public static final Short DATA_TYPE_ASCII = 0x02;
    public static final Short DATA_TYPE_MD5 = 0x03;
    public static final Short EVENT_TYPE_CACHING = 0x00;
    public static final Short EVENT_TYPE_CACHED_KEYS = 0x01;
    public static final Short EVENT_TYPE_ENTER = 0x02;
    public static final Short EVENT_TYPE_DISARM_ALL = 0x03;
    public static final Short EVENT_TYPE_ARM_ALL = 0x04;
    public static final Short EVENT_TYPE_ARM_AWAY = 0x05;
    public static final Short EVENT_TYPE_ARM_HOME = 0x06;
    public static final Short EVENT_TYPE_EXIT_DELAY = 0x07;
    public static final Short EVENT_TYPE_ARM_1 = 0x08;
    public static final Short EVENT_TYPE_ARM_2 = 0x09;
    public static final Short EVENT_TYPE_ARM_3 = 0x0A;
    public static final Short EVENT_TYPE_ARM_4 = 0x0B;
    public static final Short EVENT_TYPE_ARM_5 = 0x0C;
    public static final Short EVENT_TYPE_ARM_6 = 0x0D;
    public static final Short EVENT_TYPE_RFID = 0x0E;
    public static final Short EVENT_TYPE_BELL = 0x0F;
    public static final Short EVENT_TYPE_FIRE = 0x10;
    public static final Short EVENT_TYPE_POLICE = 0x11;
    public static final Short EVENT_TYPE_ALERT_PANIC = 0x12;
    public static final Short EVENT_TYPE_ALERT_MEDICAL = 0x13;
    public static final Short EVENT_TYPE_GATE_OPEN = 0x14;
    public static final Short EVENT_TYPE_GATE_CLOSE = 0x15;
    public static final Short EVENT_TYPE_LOCK = 0x16;
    public static final Short EVENT_TYPE_UNLOCK = 0x17;
    public static final Short EVENT_TYPE_TEST = 0x18;
    public static final Short EVENT_TYPE_CANCEL = 0x19;
}
