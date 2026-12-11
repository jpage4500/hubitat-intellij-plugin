package hubitat.device;

import java.util.List;

/** Several commands to send at once: sendHubCommand(new HubMultiAction(cmds, Protocol.ZWAVE)) */
public class HubMultiAction {
    public HubMultiAction() {
    }

    public HubMultiAction(List<String> commands) {
    }

    public HubMultiAction(List<String> commands, Protocol protocol) {
    }

    public HubMultiAction(List<String> commands, Protocol protocol, String deviceNetworkId) {
    }

    public void add(String command) {
    }

    public void add(HubAction action) {
    }

    public void add(List<Object> actions) {
    }

    public void add(HubMultiAction actions) {
    }
}
