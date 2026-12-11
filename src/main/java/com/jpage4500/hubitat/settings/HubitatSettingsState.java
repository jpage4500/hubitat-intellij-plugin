package com.jpage4500.hubitat.settings;

import com.intellij.openapi.components.PersistentStateComponent;
import com.intellij.openapi.components.State;
import com.intellij.openapi.components.Storage;
import com.intellij.openapi.util.SimpleModificationTracker;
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
    /** last hub used (address) */
    public String hubIp = "";
    /**
     * saved hubs offered in the install dialog's dropdown (Settings → Tools → Hubitat)
     * NOTE: before per-hub options existed this was a list of IPs - loadState() moves those to hubConfigs
     */
    public List<String> hubs = new ArrayList<>();
    /** saved hubs with their connection options (HTTPS, login) */
    public List<HubConfig> hubConfigs = new ArrayList<>();
    public Map<String, Boolean> pathToAppMap;
    /** code completion for Hubitat files (Settings → Tools → Hubitat); off for people using their own GDSL/stubs */
    public boolean codeCompletion = true;
    /** Quick Documentation from the hub's own API docs (hub platform 2.5.2+), on top of the bundled stubs */
    public boolean hubDocs = true;

    /** changes whenever codeCompletion does: cached per-file completion results depend on it */
    public static final SimpleModificationTracker CODE_COMPLETION_TRACKER = new SimpleModificationTracker();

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
        // settings from before per-hub options: plain IP list
        if (hubs != null && !hubs.isEmpty()) {
            if (hubConfigs == null) hubConfigs = new ArrayList<>();
            for (String address : hubs) {
                if (findHub(address) == null) hubConfigs.add(new HubConfig(address));
            }
            hubs = new ArrayList<>();
        }
    }

    /**
     * NOTE: not named getHubs() - XmlSerializer would treat it as a bean property
     *
     * @return addresses of the saved hubs; includes the last-used hub (settings saved before the hub list existed
     * only had that)
     */
    public List<String> hubList() {
        List<String> list = new ArrayList<>();
        for (HubConfig hub : hubConfigList()) list.add(hub.address);
        return list;
    }

    /**
     * NOTE: not named getHubConfigs() - see hubList()
     *
     * @return copies of the saved hubs, including the last-used hub
     */
    public List<HubConfig> hubConfigList() {
        List<HubConfig> list = new ArrayList<>();
        if (hubConfigs != null) {
            for (HubConfig hub : hubConfigs) list.add(hub.copy());
        }
        if (TextUtils.notEmpty(hubIp) && findHub(hubIp) == null) list.add(new HubConfig(hubIp));
        return list;
    }

    /** @return the saved hub with this address, or null */
    public HubConfig findHub(String address) {
        if (hubConfigs == null || TextUtils.isEmpty(address)) return null;
        String trimmed = address.trim();
        for (HubConfig hub : hubConfigs) {
            if (TextUtils.equalsIgnoreCase(hub.address, trimmed)) return hub;
        }
        return null;
    }

    /**
     * @return how to connect to this hub: its saved options, or plain HTTP for a hub that isn't saved (eg: from a
     * "hub:" comment). A copy - safe to use off the EDT
     */
    public HubConfig hubConfig(String address) {
        HubConfig hub = findHub(address);
        return hub != null ? hub.copy() : new HubConfig(address != null ? address.trim() : "");
    }

    /** the default hub (last used), or null if none */
    public HubConfig defaultHub() {
        return TextUtils.isEmpty(hubIp) ? null : hubConfig(hubIp);
    }

    /**
     * remember a hub that was just used: becomes the default and is added to the dropdown list
     */
    public void useHub(String address) {
        if (TextUtils.isEmpty(address)) return;
        hubIp = address;
        if (hubConfigs == null) hubConfigs = new ArrayList<>();
        if (findHub(address) == null) hubConfigs.add(new HubConfig(address));
    }

    /**
     * NOTE: not named isCodeCompletion() - XmlSerializer would treat it as a bean property
     */
    public static boolean codeCompletionEnabled() {
        HubitatSettingsState state = getInstance();
        return state == null || state.codeCompletion;
    }

    /**
     * turn code completion on/off; takes effect in open projects right away (see CodeCompletionRefresh)
     */
    public void changeCodeCompletion(boolean enabled) {
        if (codeCompletion == enabled) return;
        codeCompletion = enabled;
        CODE_COMPLETION_TRACKER.incModificationCount();
        CodeCompletionRefresh.refreshOpenProjects(enabled);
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
