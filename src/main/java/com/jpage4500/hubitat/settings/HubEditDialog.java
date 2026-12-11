package com.jpage4500.hubitat.settings;

import com.intellij.openapi.ui.DialogWrapper;
import com.intellij.openapi.ui.ValidationInfo;
import com.intellij.ui.components.JBCheckBox;
import com.intellij.ui.components.JBPasswordField;
import com.intellij.ui.components.JBTextField;
import com.intellij.util.ui.FormBuilder;
import com.intellij.util.ui.JBUI;
import com.jpage4500.hubitat.utils.TextUtils;
import org.jetbrains.annotations.Nullable;

import javax.swing.*;
import java.awt.*;

/**
 * Add/edit one hub in Settings → Tools → Hubitat: address, HTTPS and Hub Login Security
 */
class HubEditDialog extends DialogWrapper {
    private final JBTextField addressField = new JBTextField();
    private final JBCheckBox httpsBox = new JBCheckBox("Use HTTPS");
    private final JBCheckBox ignoreCertBox = new JBCheckBox("Accept the hub's self-signed certificate");
    private final JBCheckBox loginBox = new JBCheckBox("Hub Login Security is enabled on this hub");
    private final JBTextField usernameField = new JBTextField();
    private final JBPasswordField passwordField = new JBPasswordField();
    /** true when a password is already saved and the field was left empty: keep it */
    private final boolean hasSavedPassword;

    /**
     * @param hub           hub to edit, or null to add one
     * @param savedPassword the hub's saved password, or null
     */
    HubEditDialog(Component parent, @Nullable HubConfig hub, @Nullable String savedPassword) {
        super(parent, true);
        setTitle(hub == null ? "Add Hub" : "Edit Hub");
        hasSavedPassword = TextUtils.notEmpty(savedPassword);
        if (hub != null) {
            addressField.setText(hub.address);
            httpsBox.setSelected(hub.https);
            ignoreCertBox.setSelected(hub.ignoreCertErrors);
            loginBox.setSelected(hub.loginEnabled());
            usernameField.setText(hub.username);
        } else {
            ignoreCertBox.setSelected(true);
        }
        addressField.getEmptyText().setText("192.168.0.200");
        passwordField.getEmptyText().setText(hasSavedPassword ? "(saved - leave empty to keep)" : "");
        httpsBox.addActionListener(e -> updateEnabled());
        loginBox.addActionListener(e -> updateEnabled());
        updateEnabled();
        init();
    }

    private void updateEnabled() {
        ignoreCertBox.setEnabled(httpsBox.isSelected());
        usernameField.setEnabled(loginBox.isSelected());
        passwordField.setEnabled(loginBox.isSelected());
    }

    @Override
    protected @Nullable JComponent createCenterPanel() {
        JLabel portNote = new JLabel("IP address or host name, with an optional port (HTTPS uses " + HubConfig.HTTPS_PORT + " if none is given)");
        portNote.setForeground(JBUI.CurrentTheme.ContextHelp.FOREGROUND);
        JPanel panel = FormBuilder.createFormBuilder()
                .addLabeledComponent("Hub address:", addressField)
                .addComponentToRightColumn(portNote, 0)
                .addComponent(httpsBox, JBUI.scale(8))
                .addComponent(withIndent(ignoreCertBox))
                .addComponent(loginBox, JBUI.scale(8))
                .addLabeledComponent("User name:", usernameField)
                .addLabeledComponent("Password:", passwordField)
                .getPanel();
        panel.setPreferredSize(JBUI.size(480, -1));
        return panel;
    }

    private static JComponent withIndent(JComponent component) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(JBUI.Borders.emptyLeft(20));
        panel.add(component, BorderLayout.CENTER);
        return panel;
    }

    @Override
    public @Nullable JComponent getPreferredFocusedComponent() {
        return addressField;
    }

    @Override
    protected @Nullable ValidationInfo doValidate() {
        if (!TextUtils.isValidHubAddress(addressField.getText().trim())) {
            return new ValidationInfo("Enter an IP address or host name, eg: 192.168.0.200", addressField);
        }
        if (loginBox.isSelected()) {
            if (TextUtils.isEmpty(usernameField.getText().trim())) {
                return new ValidationInfo("Enter the hub's user name", usernameField);
            }
            if (!hasSavedPassword && passwordField.getPassword().length == 0) {
                return new ValidationInfo("Enter the hub's password", passwordField);
            }
        }
        return null;
    }

    HubConfig getHub() {
        HubConfig hub = new HubConfig(addressField.getText().trim());
        hub.https = httpsBox.isSelected();
        hub.ignoreCertErrors = ignoreCertBox.isSelected();
        hub.username = loginBox.isSelected() ? usernameField.getText().trim() : "";
        return hub;
    }

    /**
     * @return the new password, "" to remove the saved one (login turned off), or null to keep the saved one
     */
    @Nullable
    String getNewPassword() {
        if (!loginBox.isSelected()) return "";
        char[] password = passwordField.getPassword();
        return password.length == 0 ? null : new String(password);
    }
}
