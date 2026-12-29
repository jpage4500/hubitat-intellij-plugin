package hubitat.helper;

import hubitat.helper.interfaces.EventStream;
import hubitat.helper.interfaces.Mqtt;
import hubitat.helper.interfaces.RawSocket;
import hubitat.helper.interfaces.WebSocket;

/** The interfaces object in a driver: interfaces.webSocket.connect(url) */
public abstract class InterfaceHelper {
    public EventStream eventStream;
    public WebSocket webSocket;
    public RawSocket rawSocket;
    public Mqtt mqtt;
}
