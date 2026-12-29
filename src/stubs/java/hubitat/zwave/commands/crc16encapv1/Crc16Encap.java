package hubitat.zwave.commands.crc16encapv1;

import hubitat.zwave.Command;

import java.util.List;

public class Crc16Encap extends Command {
    public Integer checksum;
    public Short command;
    public Short commandClass;
    public List<Short> data;
}
