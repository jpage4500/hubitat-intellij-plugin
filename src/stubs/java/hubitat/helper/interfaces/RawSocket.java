package hubitat.helper.interfaces;

import java.util.Map;

/** interfaces.rawSocket: a TCP connection; data arrives in the driver's parse(), status in socketStatus() */
public abstract class RawSocket {
    public abstract void connect(String ip, int port);

    public abstract void connect(String ip, int port, Map<String, Object> options);

    public abstract void close();

    public abstract void sendMessage(String message);
}
