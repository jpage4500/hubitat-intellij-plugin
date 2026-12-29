package hubitat.zwave.commands.notificationv6;

import hubitat.zwave.Command;

import java.util.Map;

public class EventSupportedReport extends Command {
    public Short notificationType;
    public Map<String, Object> supportedEvents;
}
