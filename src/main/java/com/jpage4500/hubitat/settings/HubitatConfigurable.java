package com.jpage4500.hubitat.settings;

import com.intellij.openapi.options.Configurable;
import com.jpage4500.hubitat.docs.HubDocsService;
import org.jetbrains.annotations.Nls;
import org.jetbrains.annotations.Nullable;

import javax.swing.*;
import java.util.List;
import java.util.Objects;

/**
 * Settings → Tools → Hubitat (registered as an applicationConfigurable in plugin.xml)
 */
public class HubitatConfigurable implements Configurable {
    private HubitatSettingsComponent component;

    @Nls(capitalization = Nls.Capitalization.Title)
    @Override
    public String getDisplayName() {
        return "Hubitat";
    }

    @Override
    public @Nullable JComponent createComponent() {
        component = new HubitatSettingsComponent();
        return component.getPanel();
    }

    @Override
    public boolean isModified() {
        HubitatSettingsState state = HubitatSettingsState.getInstance();
        return !Objects.equals(component.getHubs(), state.hubConfigList())
                || component.hasPasswordChanges()
                || component.isCodeCompletion() != state.codeCompletion
                || component.isHubDocs() != state.hubDocs;
    }

    @Override
    public void apply() {
        HubitatSettingsState state = HubitatSettingsState.getInstance();
        HubConfig oldDefault = state.defaultHub();
        boolean oldHubDocs = state.hubDocs;
        List<HubConfig> hubs = component.getHubs();
        state.hubConfigs = hubs;
        component.applyPasswords(hubs);
        // removed the default hub from the list: fall back to the first remaining one
        // NOTE: otherwise hubList() would add it right back
        if (state.findHub(state.hubIp) == null) {
            state.hubIp = hubs.isEmpty() ? "" : hubs.get(0).address;
        }
        state.changeCodeCompletion(component.isCodeCompletion());
        state.hubDocs = component.isHubDocs();
        // docs come from the default hub: (re)download if they were turned on or how to reach it changed
        if (state.hubDocs && (!oldHubDocs || !Objects.equals(oldDefault, state.defaultHub()))) {
            HubDocsService.getInstance().refresh(true);
        }
    }

    @Override
    public void reset() {
        HubitatSettingsState state = HubitatSettingsState.getInstance();
        component.setHubs(state.hubConfigList());
        component.setCodeCompletion(state.codeCompletion);
        component.setHubDocs(state.hubDocs);
    }

    @Override
    public void disposeUIResources() {
        component = null;
    }
}
