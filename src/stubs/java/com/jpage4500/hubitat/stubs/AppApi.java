package com.jpage4500.hubitat.stubs;

import com.hubitat.app.ChildDeviceWrapper;
import com.hubitat.app.InstalledAppWrapper;

import java.util.List;
import java.util.Map;

/** Available in apps (in addition to {@link CommonApi}). */
public abstract class AppApi {
    /** this installed app */
    public InstalledAppWrapper app;

    /** like state, but every change is saved immediately */
    public Map<String, Object> atomicState;

    /** definition(name: "My App", namespace: "me", author: "Me", description: "..", category: "", iconUrl: "") */
    public abstract void definition(Map<String, Object> options);

    // ---- pages ----

    /** page(name: "mainPage", title: "Settings", install: true, uninstall: true) { section { .. } } */
    public abstract void page(Map<String, Object> options);

    public abstract void page(Map<String, Object> options, Object closure);

    /** in preferences: names a method that returns dynamicPage(..) */
    public abstract void page(String name, String title, Object closure);

    public abstract Map<String, Object> dynamicPage(Map<String, Object> options, Object closure);

    public abstract void paragraph(String text);

    public abstract void paragraph(Map<String, Object> options, String text);

    public abstract void href(Map<String, Object> options);

    public abstract void href(String page, Map<String, Object> options);

    public abstract void label(Map<String, Object> options);

    public abstract void mode(Map<String, Object> options);

    // ---- events ----

    /** subscribe(switches, "switch.on", "switchOnHandler") */
    public abstract void subscribe(Object deviceOrLocation, String attribute, Object handler);

    public abstract void subscribe(Object deviceOrLocation, String attribute, Object handler, Map<String, Object> options);

    public abstract void subscribe(Object deviceOrLocation, Object handler);

    public abstract void unsubscribe();

    public abstract void unsubscribe(Object deviceOrLocation);

    // ---- OAuth / endpoints ----

    public abstract void mappings(Object closure);

    /** path("/devices") { action: [GET: "listDevices"] } */
    public abstract void path(String path, Object closure);

    public abstract String createAccessToken();

    public abstract String getFullLocalApiServerUrl();

    public abstract String getFullApiServerUrl();

    public abstract Object render(Map<String, Object> options);

    // ---- children ----

    public abstract Object getParent();

    public abstract List<Object> getChildApps();

    public abstract Object addChildApp(String namespace, String name, String label);

    public abstract List<ChildDeviceWrapper> getChildDevices();

    public abstract ChildDeviceWrapper getChildDevice(String deviceNetworkId);

    public abstract ChildDeviceWrapper addChildDevice(String namespace, String typeName, String deviceNetworkId,
                                                      Map<String, Object> properties);

    public abstract void deleteChildDevice(String deviceNetworkId);
}
