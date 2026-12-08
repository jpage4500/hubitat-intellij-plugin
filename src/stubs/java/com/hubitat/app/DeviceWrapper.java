package com.hubitat.app;

import java.util.Date;
import java.util.List;
import java.util.Map;

/** A device: {@code device} in a driver, or a device selected in an app's input. */
public interface DeviceWrapper {
    Long getId();

    String getName();

    String getLabel();

    /** label if set, otherwise name */
    String getDisplayName();

    String getDeviceNetworkId();

    void setDeviceNetworkId(String deviceNetworkId);

    /** current value of an attribute, eg: currentValue("switch") */
    Object currentValue(String attributeName);

    Object currentValue(String attributeName, boolean skipCache);

    Object currentState(String attributeName);

    String getDataValue(String name);

    void updateDataValue(String name, String value);

    void removeDataValue(String name);

    /** change one of the device's preferences, eg: updateSetting("debugLog", [value: "false", type: "bool"]) */
    void updateSetting(String name, Map<String, Object> options);

    void updateSetting(String name, Object value);

    void removeSetting(String name);

    boolean hasCapability(String capability);

    boolean hasCommand(String command);

    boolean hasAttribute(String attribute);

    List<Object> getCapabilities();

    List<Object> getSupportedAttributes();

    List<Object> getSupportedCommands();

    List<Object> eventsSince(Date startDate);
}
