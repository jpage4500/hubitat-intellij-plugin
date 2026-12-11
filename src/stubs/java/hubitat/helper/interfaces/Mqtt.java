package hubitat.helper.interfaces;

import java.util.Map;

/** interfaces.mqtt: messages arrive in the driver's parse(), status in mqttClientStatus() */
public abstract class Mqtt {
    public abstract void connect(String broker, String clientId, String username, String password);

    public abstract void connect(String broker, String clientId, String username, String password,
                                 Map<String, Object> options);

    public abstract void disconnect();

    public abstract void subscribe(String topicFilter);

    public abstract void subscribe(String topicFilter, int qos);

    public abstract boolean isConnected();

    public abstract void unsubscribe(String topicFilter);

    public abstract void publish(String topic, String payload);

    public abstract void publish(String topic, String payload, int qos);

    public abstract void publish(String topic, String payload, int qos, boolean retained);

    /** a message from parse(String description): [topic: .., payload: ..] */
    public abstract Map<String, Object> parseMessage(String description);
}
