package com.jpage4500.hubitat.settings;

import com.intellij.openapi.components.PersistentStateComponent;
import com.intellij.openapi.components.State;
import com.intellij.openapi.components.Storage;
import com.intellij.util.xmlb.XmlSerializerUtil;
import com.jpage4500.hubitat.utils.TextUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@State(
    name = "HubitatSettingsState",
    storages = @Storage("HubitatPlugin.xml")
)
public class HubitatSettingsState implements PersistentStateComponent<HubitatSettingsState> {
    // values to be persisted
    /** last hub used */
    public String hubIp = "";
    /** saved hubs offered in the install dialog's dropdown (Settings → Tools → Hubitat) */
    public List<String> hubs = new ArrayList<>();
    public Map<String, Boolean> pathToAppMap;

    public static HubitatSettingsState getInstance() {
        return com.intellij.openapi.application.ApplicationManager.getApplication().getService(HubitatSettingsState.class);
    }

    @Nullable
    @Override
    public HubitatSettingsState getState() {
        return this;
    }

    @Override
    public void loadState(@NotNull HubitatSettingsState state) {
        XmlSerializerUtil.copyBean(state, this);
    }

    /**
     * NOTE: not named getHubs() - XmlSerializer would treat it as a bean property
     *
     * @return copy of saved hubs; includes the last-used hub (settings saved before the hub list existed only had that)
     */
    public List<String> hubList() {
        List<String> list = new ArrayList<>();
        if (hubs != null) list.addAll(hubs);
        if (TextUtils.notEmpty(hubIp) && !list.contains(hubIp)) list.add(hubIp);
        return list;
    }

    /**
     * remember a hub that was just used: becomes the default and is added to the dropdown list
     */
    public void useHub(String ip) {
        if (TextUtils.isEmpty(ip)) return;
        hubIp = ip;
        if (hubs == null) hubs = new ArrayList<>();
        if (!hubs.contains(ip)) hubs.add(ip);
    }

    public Boolean getPathToApp(String appName) {
        if (pathToAppMap == null) return null;
        return pathToAppMap.get(appName);
    }

    public void setPathToApp(String path, Boolean isApp) {
        if (pathToAppMap == null) pathToAppMap = new HashMap<>();
        pathToAppMap.put(path, isApp);
    }

}
