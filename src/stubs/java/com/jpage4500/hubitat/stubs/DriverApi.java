package com.jpage4500.hubitat.stubs;

import com.hubitat.app.ChildDeviceWrapper;
import com.hubitat.app.DeviceWrapper;
import hubitat.device.HubAction;

import java.util.List;
import java.util.Map;

/** Available in device drivers (in addition to {@link CommonApi}). */
public abstract class DriverApi {
    /** the device this driver is running for */
    public DeviceWrapper device;

    // ---- metadata { definition(..) { .. } } ----

    public abstract void metadata(Object closure);

    /** definition(name: "My Driver", namespace: "me", author: "Me") { capability "Switch" } */
    public abstract void definition(Map<String, Object> options, Object closure);

    /** capability "Switch" */
    public abstract void capability(String capability);

    /** attribute "status", "string" */
    public abstract void attribute(String name, String type);

    /** attribute "mode", "enum", ["on", "off"] */
    public abstract void attribute(String name, String type, List<Object> values);

    public abstract void command(String name);

    /** command "setLevel", [[name: "level", type: "NUMBER"]] */
    public abstract void command(String name, List<Object> parameters);

    public abstract void fingerprint(Map<String, Object> options);

    // ---- runtime ----

    /** sendEvent(name: "switch", value: "on") */
    public abstract void sendEvent(Map<String, Object> properties);

    public abstract void sendHubCommand(HubAction action);

    public abstract void sendHubCommand(List<HubAction> actions);

    public abstract Object getParent();

    public abstract List<ChildDeviceWrapper> getChildDevices();

    public abstract ChildDeviceWrapper getChildDevice(String deviceNetworkId);

    public abstract ChildDeviceWrapper addChildDevice(String namespace, String typeName, String deviceNetworkId,
                                                      Map<String, Object> properties);

    /** a driver in the same namespace as this one */
    public abstract ChildDeviceWrapper addChildDevice(String typeName, String deviceNetworkId, Map<String, Object> properties);

    public abstract void deleteChildDevice(String deviceNetworkId);

    public abstract String getDataValue(String name);

    public abstract void updateDataValue(String name, String value);
}
