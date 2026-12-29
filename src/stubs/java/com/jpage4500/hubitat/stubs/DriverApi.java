package com.jpage4500.hubitat.stubs;

import com.hubitat.app.ChildDeviceWrapper;
import com.hubitat.app.DeviceWrapper;
import hubitat.device.HubAction;
import hubitat.device.HubMultiAction;
import hubitat.helper.InterfaceHelper;
import hubitat.zigbee.Zigbee;
import hubitat.zwave.Command;
import hubitat.zwave.Zwave;

import java.util.List;
import java.util.Map;

/** Available in device drivers (in addition to {@link CommonApi}). */
public abstract class DriverApi {
    /** the device this driver is running for */
    public DeviceWrapper device;

    /** Z-Wave commands: zwave.batteryV1.batteryGet().format(), zwave.parse(description) */
    public Zwave zwave;

    /** Zigbee commands: zigbee.on(), zigbee.readAttribute(0x0006, 0x0000) */
    public Zigbee zigbee;

    /** interfaces.webSocket, interfaces.mqtt, interfaces.rawSocket, interfaces.eventStream */
    public InterfaceHelper interfaces;

    /** the hub's Z-Wave node id, eg: for an association: nodeId: [zwaveHubNodeId] */
    public Short zwaveHubNodeId;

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

    public abstract void sendHubCommand(HubMultiAction actions);

    /** a map for an event, returned from parse() to send it */
    public abstract Map<String, Object> createEvent(Map<String, Object> properties);

    /** a command to send in reply, returned from parse() */
    public abstract HubAction response(String command);

    public abstract HubAction response(Command command);

    public abstract HubMultiAction response(List<Object> commands);

    /** the commands with a delay between each one: delayBetween(cmds, 200) */
    public abstract List<String> delayBetween(List<String> commands, long delayMillis);

    public abstract List<String> delayBetween(List<String> commands);

    /** the Z-Wave command, encrypted when the device joined securely (S0 or S2) */
    public abstract String zwaveSecureEncap(String command);

    public abstract String zwaveSecureEncap(Command command);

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
