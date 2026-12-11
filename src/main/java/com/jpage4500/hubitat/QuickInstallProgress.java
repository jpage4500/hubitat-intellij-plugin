package com.jpage4500.hubitat;

import com.intellij.notification.Notification;
import com.intellij.notification.NotificationAction;
import com.intellij.notification.NotificationGroupManager;
import com.intellij.notification.NotificationType;
import com.intellij.openapi.progress.ProgressIndicator;
import com.intellij.openapi.project.Project;
import com.intellij.openapi.util.text.StringUtil;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

/**
 * Quick install (no dialog): progress shows in the status bar, the result as a notification balloon
 */
class QuickInstallProgress implements InstallProgress {
    /** must match the notificationGroup id in plugin.xml */
    static final String NOTIFICATION_GROUP = "Hubitat";

    /** an error can be a whole HTML page from the hub; keep the balloon readable */
    private static final int MAX_MESSAGE_LENGTH = 300;

    private final Project project;
    private final HubitatAction.DriverDetails details;
    private final ProgressIndicator indicator;
    private final Consumer<String> openDialog;
    private final List<String> results = new ArrayList<>();

    /**
     * @param openDialog opens the install dialog, pre-filled with the results so far (used when the install fails)
     */
    QuickInstallProgress(Project project, HubitatAction.DriverDetails details, ProgressIndicator indicator,
                         Consumer<String> openDialog) {
        this.project = project;
        this.details = details;
        this.indicator = indicator;
        this.openDialog = openDialog;
    }

    @Override
    public synchronized void addResult(String text) {
        results.add(text);
        indicator.setText(text);
    }

    @Override
    public void done() {
        String type = details.type != null ? details.type.title : "Code";
        String message = "✅ " + type + " \"" + details.name + "\" uploaded to " + details.hubIp;
        createNotification(message, NotificationType.INFORMATION).notify(project);
    }

    @Override
    public void failed() {
        String log;
        String lastResult;
        synchronized (this) {
            log = String.join("\n", results);
            lastResult = results.isEmpty() ? "❌ Install failed" : results.get(results.size() - 1);
        }
        fail(lastResult, log);
    }

    /**
     * unexpected error (exception) - no failed() call is coming
     */
    void failed(Throwable error) {
        String message = "❌ " + (error.getMessage() != null ? error.getMessage() : error.getClass().getSimpleName());
        addResult(message);
        failed();
    }

    private void fail(String message, String log) {
        Notification notification = createNotification(message, NotificationType.ERROR);
        notification.setTitle("Hubitat install failed");
        notification.addAction(NotificationAction.createSimpleExpiring("Open Install Dialog…", () -> openDialog.accept(log)));
        notification.notify(project);
    }

    private static Notification createNotification(String message, NotificationType type) {
        String content = StringUtil.escapeXmlEntities(StringUtil.shortenTextWithEllipsis(message, MAX_MESSAGE_LENGTH, 0));
        return NotificationGroupManager.getInstance()
                .getNotificationGroup(NOTIFICATION_GROUP)
                .createNotification("Hubitat", content, type);
    }
}
