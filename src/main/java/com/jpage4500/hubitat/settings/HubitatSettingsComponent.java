package com.jpage4500.hubitat.settings;

import com.intellij.ide.DataManager;
import com.intellij.ide.plugins.PluginManagerCore;
import com.intellij.openapi.extensions.PluginId;
import com.intellij.openapi.keymap.KeymapUtil;
import com.intellij.openapi.options.Configurable;
import com.intellij.openapi.options.ShowSettingsUtil;
import com.intellij.openapi.options.ex.Settings;
import com.intellij.ui.CollectionListModel;
import com.intellij.ui.TitledSeparator;
import com.intellij.ui.ToolbarDecorator;
import com.intellij.ui.components.ActionLink;
import com.intellij.ui.components.JBCheckBox;
import com.intellij.ui.components.JBLabel;
import com.intellij.ui.components.JBList;
import com.intellij.util.ui.FormBuilder;
import com.intellij.util.ui.JBUI;
import com.intellij.util.ui.UIUtil;
import com.jpage4500.hubitat.HubitatQuickAction;
import com.jpage4500.hubitat.utils.TextUtils;

import javax.swing.*;
import javax.swing.text.View;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.event.HierarchyEvent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Settings → Tools → Hubitat
 */
public class HubitatSettingsComponent {
    private final JPanel panel;
    private final CollectionListModel<HubConfig> hubModel = new CollectionListModel<>();
    private final ActionLink shortcutLink;
    private final JBCheckBox codeCompletionBox;
    private final JBCheckBox hubDocsBox;
    /**
     * password changes made in this page, saved by apply(): address -> new password ("" = remove)
     * NOTE: passwords live in the IDE's password safe, not in the settings file
     */
    private final Map<String, String> passwordChanges = new HashMap<>();

    /** code completion lives in hubitat-groovy.xml, loaded only with this plugin */
    private static final PluginId GROOVY_PLUGIN = PluginId.getId("org.intellij.groovy");

    public HubitatSettingsComponent() {
        JBList<HubConfig> hubList = new JBList<>(hubModel);
        hubList.getEmptyText().setText("No hubs saved yet");
        JPanel hubPanel = ToolbarDecorator.createDecorator(hubList)
                .setAddAction(button -> editHub(-1))
                .setEditAction(button -> editHub(hubList.getSelectedIndex()))
                .setRemoveAction(button -> {
                    for (HubConfig hub : hubList.getSelectedValuesList()) {
                        hubModel.remove(hub);
                        passwordChanges.put(hub.address, "");
                    }
                })
                .createPanel();
        hubPanel.setPreferredSize(JBUI.size(300, 140));

        WrappingText quickText = new WrappingText(
                "Upload the current file with one keystroke: Quick Install to Hubitat uploads in the background and " +
                        "shows the result as a notification. It opens the install dialog only when the hub or " +
                        "app/driver type isn't known yet, or if the install fails.");
        shortcutLink = new ActionLink("", (ActionListener) e -> openKeymap());

        boolean groovyAvailable = PluginManagerCore.isPluginInstalled(GROOVY_PLUGIN) && !PluginManagerCore.isDisabled(GROOVY_PLUGIN);
        codeCompletionBox = new JBCheckBox(groovyAvailable ? "Enable code completion" : "Enable code completion (needs the Groovy plugin)");
        codeCompletionBox.setEnabled(groovyAvailable);
        WrappingText completionText = new WrappingText(
                "Autocomplete Hubitat methods, inputs and classes in apps and drivers.");
        hubDocsBox = new JBCheckBox("Show the hub's own API documentation in Quick Documentation");
        hubDocsBox.setEnabled(groovyAvailable);
        WrappingText hubDocsText = new WrappingText(
                "Downloads the API docs from the default hub (the one used last) and keeps a copy for when it's " +
                        "offline. Needs hub platform 2.5.2 or newer; otherwise the built-in descriptions are shown.");
        // the shortcut may have changed in Keymap since this page was built; refresh whenever it's shown
        panel = FormBuilder.createFormBuilder()
                .addLabeledComponent(new JBLabel("Hubs:"), hubPanel, true)
                .addComponent(new TitledSeparator("Quick Install"), JBUI.scale(16))
                .addComponent(quickText)
                .addComponent(shortcutLink, JBUI.scale(8))
                .addComponent(new TitledSeparator("Code Completion"), JBUI.scale(16))
                .addComponent(codeCompletionBox)
                .addComponent(completionText, JBUI.scale(4))
                .addComponent(hubDocsBox, JBUI.scale(8))
                .addComponent(hubDocsText, JBUI.scale(4))
                .addComponentFillVertically(new JPanel(), 0)
                .getPanel();
        panel.addHierarchyListener(e -> {
            if ((e.getChangeFlags() & HierarchyEvent.SHOWING_CHANGED) != 0 && panel.isShowing()) updateShortcutLink();
        });
        updateShortcutLink();
    }

    private void updateShortcutLink() {
        String shortcut = KeymapUtil.getFirstKeyboardShortcutText(HubitatQuickAction.ID);
        shortcutLink.setText(TextUtils.isEmpty(shortcut) ? "Assign a keyboard shortcut" : "Change keyboard shortcut (" + shortcut + ")");
    }

    /**
     * jump to Keymap, filtered to the quick install action
     * NOTE: navigates within the Settings dialog we're in (public API) rather than opening a second dialog
     */
    private void openKeymap() {
        Settings settings = Settings.KEY.getData(DataManager.getInstance().getDataContext(panel));
        if (settings != null) {
            Configurable keymap = settings.find("preferences.keymap");
            if (keymap != null) {
                settings.select(keymap, HubitatQuickAction.TEXT);
                return;
            }
        }
        ShowSettingsUtil.getInstance().showSettingsDialog(null, "Keymap");
    }

    /**
     * add (index -1) or edit a hub
     */
    private void editHub(int index) {
        HubConfig old = index >= 0 ? hubModel.getElementAt(index) : null;
        String savedPassword = old != null ? savedPassword(old.address) : null;
        HubEditDialog dialog = new HubEditDialog(panel, old, savedPassword);
        if (!dialog.showAndGet()) return;
        HubConfig hub = dialog.getHub();
        String password = dialog.getNewPassword();
        // renamed: the password is stored by address
        if (old != null && !old.address.equalsIgnoreCase(hub.address)) {
            if (password == null) password = savedPassword;
            passwordChanges.put(old.address, "");
        }
        if (password != null) passwordChanges.put(hub.address, password);
        // the same address twice would be ambiguous: replace it
        for (int i = 0; i < hubModel.getSize(); i++) {
            if (i != index && hubModel.getElementAt(i).address.equalsIgnoreCase(hub.address)) {
                hubModel.remove(i);
                if (index > i) index--;
                break;
            }
        }
        if (index >= 0) hubModel.setElementAt(hub, index);
        else hubModel.add(hub);
    }

    /** password typed in this page but not applied yet, else the saved one */
    private String savedPassword(String address) {
        if (passwordChanges.containsKey(address)) {
            String changed = passwordChanges.get(address);
            return TextUtils.isEmpty(changed) ? null : changed;
        }
        return HubCredentials.getPassword(address);
    }

    public JPanel getPanel() {
        return panel;
    }

    public List<HubConfig> getHubs() {
        return new ArrayList<>(hubModel.getItems());
    }

    public void setHubs(List<HubConfig> hubs) {
        hubModel.replaceAll(hubs);
        passwordChanges.clear();
    }

    public boolean hasPasswordChanges() {
        return !passwordChanges.isEmpty();
    }

    /** save the passwords changed in this page to the password safe */
    public void applyPasswords(List<HubConfig> hubs) {
        for (Map.Entry<String, String> entry : passwordChanges.entrySet()) {
            String address = entry.getKey();
            String username = "";
            for (HubConfig hub : hubs) {
                if (hub.address.equalsIgnoreCase(address)) username = hub.username;
            }
            HubCredentials.setPassword(address, username, entry.getValue());
        }
        passwordChanges.clear();
    }

    public boolean isHubDocs() {
        return hubDocsBox.isSelected();
    }

    public void setHubDocs(boolean enabled) {
        hubDocsBox.setSelected(enabled);
    }

    public boolean isCodeCompletion() {
        return codeCompletionBox.isSelected();
    }

    public void setCodeCompletion(boolean enabled) {
        codeCompletionBox.setSelected(enabled);
    }

    /**
     * Read-only text that wraps to whatever width the layout gives it, like the description on a built-in settings page
     * <p>
     * NOTE: a JLabel never wraps, and a wrapping JTextArea reports its unwrapped width as preferred - in a GridBagLayout
     * (FormBuilder) that either overflows or collapses. This reports a small preferred width so the layout stretches it,
     * and the height of the text wrapped at its current width.
     */
    private static class WrappingText extends JTextArea {
        private static final int MIN_WIDTH = 200;
        /** before the first layout there's no width yet; guess one so the first height isn't a single line */
        private static final int INITIAL_WIDTH = 500;
        private int lastWidth;

        WrappingText(String text) {
            super(text);
            setLineWrap(true);
            setWrapStyleWord(true);
            setEditable(false);
            setFocusable(false);
            setOpaque(false);
            setBorder(JBUI.Borders.empty());
            setFont(UIUtil.getLabelFont());
            setForeground(UIUtil.getLabelForeground());
            // height depends on width: re-layout after the width changes
            addComponentListener(new ComponentAdapter() {
                @Override
                public void componentResized(ComponentEvent e) {
                    if (getWidth() != lastWidth) {
                        lastWidth = getWidth();
                        revalidate();
                    }
                }
            });
        }

        @Override
        public Dimension getPreferredSize() {
            int width = getWidth() > 0 ? getWidth() : JBUI.scale(INITIAL_WIDTH);
            Insets insets = getInsets();
            View root = getUI().getRootView(this);
            root.setSize(Math.max(1, width - insets.left - insets.right), Integer.MAX_VALUE);
            int height = (int) Math.ceil(root.getPreferredSpan(View.Y_AXIS)) + insets.top + insets.bottom;
            return new Dimension(JBUI.scale(MIN_WIDTH), height);
        }

        @Override
        public Dimension getMinimumSize() {
            return getPreferredSize();
        }
    }
}
