package com.jpage4500.hubitat.settings;

import com.intellij.openapi.ui.InputValidator;
import com.intellij.openapi.ui.Messages;
import com.intellij.ui.CollectionListModel;
import com.intellij.ui.ToolbarDecorator;
import com.intellij.ui.components.JBLabel;
import com.intellij.ui.components.JBList;
import com.intellij.util.ui.FormBuilder;
import com.intellij.util.ui.JBUI;
import com.intellij.util.ui.UIUtil;
import com.jpage4500.hubitat.utils.TextUtils;

import javax.swing.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Settings → Tools → Hubitat
 */
public class HubitatSettingsComponent {
    private final JPanel panel;
    private final CollectionListModel<String> hubModel = new CollectionListModel<>();

    public HubitatSettingsComponent() {
        JBList<String> hubList = new JBList<>(hubModel);
        hubList.getEmptyText().setText("No hubs saved yet");
        JPanel hubPanel = ToolbarDecorator.createDecorator(hubList)
                .setAddAction(button -> {
                    String ip = askForIp(null);
                    if (ip != null && !hubModel.contains(ip)) hubModel.add(ip);
                })
                .setEditAction(button -> {
                    int index = hubList.getSelectedIndex();
                    if (index < 0) return;
                    String ip = askForIp(hubModel.getElementAt(index));
                    if (ip != null) hubModel.setElementAt(ip, index);
                })
                .createPanel();
        hubPanel.setPreferredSize(JBUI.size(300, 140));

        JBLabel quickHint = new JBLabel(
                "<html>Quick install: assign a keyboard shortcut to <b>Quick Install to Hubitat</b> in " +
                        "Settings → Keymap. It uploads in the background and shows the result as a notification, " +
                        "opening the install dialog only when the hub or app/driver type isn't known yet.</html>",
                UIUtil.ComponentStyle.SMALL, UIUtil.FontColor.BRIGHTER);

        panel = FormBuilder.createFormBuilder()
                .addLabeledComponent(new JBLabel("Hub IP addresses:"), hubPanel, true)
                .addVerticalGap(8)
                .addComponent(quickHint)
                .addComponentFillVertically(new JPanel(), 0)
                .getPanel();
    }

    /**
     * @return trimmed IP the user entered, or null if cancelled
     */
    private String askForIp(String initialValue) {
        String ip = Messages.showInputDialog(panel, "Hub IP address:", "Hubitat Hub", null, initialValue, new InputValidator() {
            @Override
            public boolean checkInput(String inputString) {
                return TextUtils.isValidIp(inputString != null ? inputString.trim() : null);
            }

            @Override
            public boolean canClose(String inputString) {
                return checkInput(inputString);
            }
        });
        return ip != null ? ip.trim() : null;
    }

    public JPanel getPanel() {
        return panel;
    }

    public List<String> getHubs() {
        return new ArrayList<>(hubModel.getItems());
    }

    public void setHubs(List<String> hubs) {
        hubModel.replaceAll(hubs);
    }
}
