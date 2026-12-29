package hubitat.zwave;

import java.util.List;

/**
 * A Z-Wave command: what zwave.batteryV1.batteryGet() returns, and what zwaveEvent() gets. The commands are in
 * hubitat.zwave.commands, one package per command class version, eg: hubitat.zwave.commands.batteryv1.BatteryReport
 */
public abstract class Command {
    /** the command class, eg: 0x80 for Battery */
    public Short commandClassId;

    /** the command within its command class */
    public Short commandId;

    /** the command as a string for the hub to send: return zwave.batteryV1.batteryGet().format() */
    public String format() {
        return "";
    }

    public List<Short> getPayload() {
        return null;
    }
}
