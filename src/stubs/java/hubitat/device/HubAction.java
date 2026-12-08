package hubitat.device;

import java.util.Map;

/** A command for the hub to send to a device: a LAN request, Z-Wave or Zigbee command. Send it with sendHubCommand(). */
public class HubAction {
    public HubAction(String command) {
    }

    public HubAction(String command, Protocol protocol) {
    }

    /** LAN request, eg: [method: "GET", path: "/status", headers: [HOST: "192.168.0.10:80"]] */
    public HubAction(Map<String, Object> params) {
    }

    public HubAction(String command, Protocol protocol, Map<String, Object> options) {
    }

    public HubAction(String command, Protocol protocol, String deviceNetworkId, Map<String, Object> options) {
    }
}
