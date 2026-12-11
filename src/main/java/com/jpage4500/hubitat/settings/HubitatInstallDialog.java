package com.jpage4500.hubitat.settings;

import com.intellij.openapi.application.Application;
import com.intellij.openapi.application.ApplicationManager;
import com.intellij.openapi.application.ModalityState;
import com.intellij.openapi.options.ShowSettingsUtil;
import com.intellij.openapi.project.Project;
import com.intellij.openapi.ui.ComboBox;
import com.intellij.openapi.ui.DialogWrapper;
import com.intellij.ui.components.ActionLink;
import com.jpage4500.hubitat.CodeType;
import com.jpage4500.hubitat.InstallProgress;
import com.jpage4500.hubitat.utils.TextUtils;
import org.jetbrains.annotations.NonNls;
import org.jetbrains.annotations.Nullable;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.List;

public class HubitatInstallDialog extends DialogWrapper implements InstallProgress {
    private ComboBox<String> hubCombo;
    private JRadioButton appRadio;
    private JRadioButton driverRadio;
    private JRadioButton libraryRadio;
    private JPanel panel;
    private JTextArea resultsArea;
    private JScrollPane resultsScroll;
    private InstallListener listener;

    public interface InstallListener {
        /**
         * @param selectedHub  hub address
         * @param selectedType null if none picked
         */
        boolean onInstall(String selectedHub, CodeType selectedType);
    }

    public void setListener(InstallListener listener) {
        this.listener = listener;
    }

    /**
     * @param hubs saved hubs offered in the dropdown (the field is still editable)
     * @param ip   hub to preselect
     */
    public HubitatInstallDialog(@Nullable Project project, List<String> hubs, String ip, CodeType type) {
        super(project);
        setTitle("Install to Hubitat");
        hubCombo = new ComboBox<>(new DefaultComboBoxModel<>(hubs.toArray(new String[0])));
        hubCombo.setEditable(true);
        // NOTE: an editable combo accepts an item that isn't in the list (eg: hub: from a comment)
        hubCombo.setSelectedItem(ip != null ? ip : "");
        appRadio = new JRadioButton("App");
        driverRadio = new JRadioButton("Device Driver");
        libraryRadio = new JRadioButton("Library");
        ButtonGroup group = new ButtonGroup();
        group.add(driverRadio);
        group.add(appRadio);
        group.add(libraryRadio);
        if (type == CodeType.APP) appRadio.setSelected(true);
        else if (type == CodeType.DRIVER) driverRadio.setSelected(true);
        else if (type == CodeType.LIBRARY) libraryRadio.setSelected(true);
        panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(4, 4, 4, 4);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.NONE;

        // Create details panel with titled border
        JPanel detailsPanel = new JPanel(new GridBagLayout());
        javax.swing.border.TitledBorder detailsBorder = BorderFactory.createTitledBorder("Details");
        detailsBorder.setTitleFont(detailsBorder.getTitleFont().deriveFont(Font.BOLD));
        detailsPanel.setBorder(detailsBorder);
        GridBagConstraints dgbc = new GridBagConstraints();
        dgbc.insets = new Insets(4, 4, 4, 4);
        dgbc.gridx = 0;
        dgbc.gridy = 0;
        dgbc.anchor = GridBagConstraints.WEST;
        dgbc.fill = GridBagConstraints.NONE;
        detailsPanel.add(new JLabel("Hub Address:"), dgbc);
        dgbc.gridx = 1;
        dgbc.weightx = 1.0;
        dgbc.fill = GridBagConstraints.HORIZONTAL;
        detailsPanel.add(hubCombo, dgbc);
        dgbc.weightx = 0;
        dgbc.gridx = 2;
        dgbc.fill = GridBagConstraints.NONE;
        // HTTPS and Hub Login Security are set per hub in settings
        ActionLink settingsLink = new ActionLink("HTTPS / login…", (ActionListener) e ->
                ShowSettingsUtil.getInstance().showSettingsDialog(project, HubitatConfigurable.class));
        detailsPanel.add(settingsLink, dgbc);
        dgbc.gridx = 0;
        dgbc.gridy = 1;
        dgbc.fill = GridBagConstraints.NONE;
        detailsPanel.add(new JLabel("Type:"), dgbc);
        dgbc.gridx = 1;
        dgbc.fill = GridBagConstraints.HORIZONTAL;
        JPanel radioPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        radioPanel.add(driverRadio);
        radioPanel.add(Box.createHorizontalStrut(12));
        radioPanel.add(appRadio);
        radioPanel.add(Box.createHorizontalStrut(12));
        radioPanel.add(libraryRadio);
        dgbc.gridwidth = 2;
        detailsPanel.add(radioPanel, dgbc);
        dgbc.gridwidth = 1;
        // Add detailsPanel to main panel
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        panel.add(detailsPanel, gbc);
        resultsArea = new JTextArea(4, 32);
        resultsArea.setEditable(false);
        // wrap long lines (eg: an error message from the hub) instead of scrolling sideways
        resultsArea.setLineWrap(true);
        resultsArea.setWrapStyleWord(true);
        resultsArea.setMinimumSize(new Dimension(200, resultsArea.getFontMetrics(resultsArea.getFont()).getHeight() * 3));
        resultsScroll = new JScrollPane(resultsArea);
        javax.swing.border.TitledBorder resultsBorder = BorderFactory.createTitledBorder("Results");
        resultsBorder.setTitleFont(resultsBorder.getTitleFont().deriveFont(Font.BOLD));
        resultsScroll.setBorder(resultsBorder);
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;
        gbc.fill = GridBagConstraints.BOTH;
        panel.add(resultsScroll, gbc);
        gbc.gridwidth = 1;
        gbc.weightx = 0;
        gbc.weighty = 0;
        gbc.fill = GridBagConstraints.NONE;

        setOKButtonText("Install");

        init();
    }

    @Override
    protected @Nullable JComponent createCenterPanel() {
        panel.setPreferredSize(new Dimension(600, 300));
        return panel;
    }

    /**
     * remember the size/position if the user resizes the dialog
     */
    @Override
    protected @NonNls @Nullable String getDimensionServiceKey() {
        return "com.jpage4500.hubitat.InstallDialog";
    }

    public String getIp() {
        // NOTE: read the editor, not getSelectedItem() - typed text isn't committed until focus leaves the field
        Object item = hubCombo.getEditor().getItem();
        return item != null ? item.toString().trim() : "";
    }

    public CodeType getCodeType() {
        if (appRadio.isSelected()) return CodeType.APP;
        else if (driverRadio.isSelected()) return CodeType.DRIVER;
        else if (libraryRadio.isSelected()) return CodeType.LIBRARY;
        else return null;
    }

    /**
     * NOTE: results are posted from a background thread; Swing must only be touched on the EDT
     * ModalityState.any() is required or updates won't run while this (modal) dialog is showing
     */
    private void onEdt(Runnable runnable) {
        Application application = ApplicationManager.getApplication();
        if (application.isDispatchThread()) runnable.run();
        else application.invokeLater(runnable, ModalityState.any());
    }

    public void setResult(String text) {
        onEdt(() -> resultsArea.setText(text));
    }

    @Override
    public void addResult(String text) {
        onEdt(() -> {
            String results = resultsArea.getText();
            if (!TextUtils.isEmpty(results)) {
                results += "\n";
            }
            results += text;
            resultsArea.setText(results);
            // keep the newest line visible
            resultsArea.setCaretPosition(resultsArea.getDocument().getLength());
        });
    }

    public void install() {
        doOKAction();
    }

    /**
     * install finished successfully - nothing left to do but close
     */
    @Override
    public void done() {
        onEdt(() -> {
            setOKButtonText("Close");
            setOKActionEnabled(true);
            JButton cancelButton = getButton(getCancelAction());
            if (cancelButton != null) {
                cancelButton.setVisible(false);
            }
            listener = null;
        });
    }

    /**
     * install failed - re-enable Install so the user can fix the IP/type and retry
     */
    @Override
    public void failed() {
        onEdt(() -> setOKActionEnabled(true));
    }

    @Override
    protected void doOKAction() {
        if (listener != null) {
            boolean isOk = listener.onInstall(getIp(), getCodeType());
            if (isOk) {
                // disable OK button
                setOKActionEnabled(false);
            }
        } else {
            // close dialog
            super.doOKAction();
        }
    }
}
