package hubitat.helper.interfaces;

import java.util.Map;

/** interfaces.eventStream: server-sent events, delivered to the driver's eventStreamStatus() and parse() */
public abstract class EventStream {
    public abstract void connect(String url);

    public abstract void connect(String url, Map<String, Object> options);

    public abstract void close();
}
