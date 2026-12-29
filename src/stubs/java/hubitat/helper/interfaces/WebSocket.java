package hubitat.helper.interfaces;

import java.util.Map;

/** interfaces.webSocket: messages arrive in the driver's parse(), status in webSocketStatus() */
public abstract class WebSocket {
    public abstract void connect(String url);

    public abstract void connect(String url, Map<String, Object> options);

    public abstract void close();

    public abstract void sendMessage(String message);
}
