package com.jpage4500.hubitat;

import com.intellij.openapi.actionSystem.AnAction;
import com.intellij.openapi.actionSystem.AnActionEvent;
import com.intellij.openapi.application.ApplicationManager;
import com.intellij.openapi.editor.Document;
import com.intellij.openapi.editor.Editor;
import com.intellij.openapi.fileEditor.FileDocumentManager;
import com.intellij.openapi.fileEditor.FileEditorManager;
import com.intellij.openapi.progress.ProgressIndicator;
import com.intellij.openapi.progress.Task;
import com.intellij.openapi.project.Project;
import com.intellij.openapi.ui.Messages;
import com.intellij.openapi.vfs.VirtualFile;
import com.jpage4500.hubitat.docs.HubDocsService;
import com.jpage4500.hubitat.models.InstallRequest;
import com.jpage4500.hubitat.models.InstallResult;
import com.jpage4500.hubitat.models.UserDeviceType;
import com.jpage4500.hubitat.settings.HubConfig;
import com.jpage4500.hubitat.settings.HubitatInstallDialog;
import com.jpage4500.hubitat.settings.HubitatSettingsState;
import com.jpage4500.hubitat.utils.ExcludeFromSerialization;
import com.jpage4500.hubitat.utils.GsonHelper;
import com.jpage4500.hubitat.utils.NetworkHelper;
import com.jpage4500.hubitat.utils.TextUtils;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class HubitatAction extends AnAction {
    private static final Logger log = LoggerFactory.getLogger(HubitatAction.class);

    private static final String TITLE = "Hubitat Plugin";

    /** true = quick install (keymap-only action): skip the dialog when the hub and type are already known */
    private final boolean quickInstall;

    public HubitatAction() {
        this(false);
    }

    protected HubitatAction(boolean quickInstall) {
        this.quickInstall = quickInstall;
    }

    public static class DriverDetails {
        public String name;
        public String namespace;
        /** hub address: IP or host name, optionally with a port */
        public String hubIp;
        /** null = unknown (ask) */
        public CodeType type;
        /** true = type is only a guess from the file name/folder: quick install still asks */
        public boolean typeGuessed;
        public Integer appId;
        @ExcludeFromSerialization
        public String text;
        /** how to connect to hubIp (HTTPS, login); looked up from settings on the EDT before installing */
        @ExcludeFromSerialization
        public HubConfig hubConfig;
        // NOTE: not shared between runs - the HUBSESSION cookie is tied to a single hub
        @ExcludeFromSerialization
        public NetworkHelper networkHelper;
        /** true once logged in to the hub (Hub Login Security) */
        public boolean loggedIn;
    }

    @Override
    public void actionPerformed(@NotNull AnActionEvent e) {
        Project project = e.getProject();
        if (project == null) return;

        // Get contents of current file in editor
        Editor editor = FileEditorManager.getInstance(project).getSelectedTextEditor();
        if (editor == null) {
            log.error("actionPerformed: No active editor");
            showWarning(project, "No active editor.");
            return;
        }

        DriverDetails details = new DriverDetails();

        // get current editor text
        Document document = editor.getDocument();
        details.text = document.getText();
        VirtualFile file = FileDocumentManager.getInstance().getFile(document);
        String fileName = file != null ? file.getName() : "";
        String filePath = file != null ? file.getPath() : "";

        log.debug("actionPerformed: {}", fileName);

        // check if this looks like a Hubitat app/driver/library
        // definition(name: "File Manager Device", namespace: "jpage4500", author: "Joe Page") {
        // library(name: "Utils", namespace: "jpage4500", author: "Joe Page")
        HubitatSource.Header header = HubitatSource.parseHeader(details.text);
        if (header == null) {
            log.error("actionPerformed: invalid app/driver file");
            showWarning(project, "This does not appear to be a Hubitat app, device driver or library (missing definition).");
            return;
        }

        // NOTE: only look *inside* definition(..) - files often contain unrelated "name:" values
        // eg: @Field static final Map APPS = ["com.netflix.ninja": [name: "Netflix"], ..]
        details.name = HubitatSource.parseValue(header.block(), "name");
        details.namespace = HubitatSource.parseValue(header.block(), "namespace");
        if (TextUtils.isEmptyAny(details.name, details.namespace)) {
            showWarning(project, "This does not appear to be a Hubitat app, device driver or library (missing name/namespace).");
            return;
        }

        // get hub IP from comments:
        // hub: 192.168.0.200
        details.hubIp = HubitatSource.parseComment(details.text, "hub");

        HubitatSettingsState state = HubitatSettingsState.getInstance();
        // if IP address not specified, use saved IP address
        if (TextUtils.isEmpty(details.hubIp) && state != null) {
            details.hubIp = state.hubIp;
            if (!TextUtils.isEmpty(details.hubIp)) log.debug("actionPerformed: cached IP: {}", details.hubIp);
        }

        if (header.library()) {
            details.type = CodeType.LIBRARY;
        } else {
            detectType(details, header.block(), filePath, state);
        }

        // quick install: nothing to ask the user - skip the dialog
        if (quickInstall && details.type != null && !details.typeGuessed && TextUtils.isValidHubAddress(details.hubIp)) {
            installInBackground(project, details, filePath);
        } else {
            showDialog(project, details, filePath, null);
        }
    }

    /**
     * prompt for hub IP + type; the dialog also shows install progress
     *
     * @param results text to pre-fill the Results area with (eg: a failed quick install), or null
     */
    private void showDialog(Project project, DriverDetails details, String filePath, String results) {
        HubitatSettingsState state = HubitatSettingsState.getInstance();
        List<String> hubs = state != null ? state.hubList() : List.of();
        HubitatInstallDialog dialog = new HubitatInstallDialog(project, hubs, details.hubIp, details.type);
        if (TextUtils.notEmpty(results)) dialog.setResult(results);
        dialog.setListener((selectedHub, selectedType) -> {
            if (selectedType == null) {
                dialog.addResult("Select an app/driver type to continue");
                log.warn("app/driver not selected ");
                return false;
            } else if (!TextUtils.isValidHubAddress(selectedHub)) {
                dialog.addResult("Invalid hub address: enter an IP address or host name");
                log.warn("Invalid hub address: {}", selectedHub);
                return false;
            }
            details.hubIp = selectedHub;
            details.type = selectedType;
            saveSelection(details, filePath);

            // run network requests on background thread
            new Thread(() -> install(dialog, details)).start();
            return true;
        });
        dialog.show();
    }

    /**
     * install without a dialog: progress in the status bar, result as a notification
     * NOTE: a failure offers to open the dialog (pre-filled with the results) so the IP/type can be fixed
     */
    private void installInBackground(Project project, DriverDetails details, String filePath) {
        log.debug("installInBackground: {}", GsonHelper.toJson(details));
        saveSelection(details, filePath);
        new Task.Backgroundable(project, "Installing to Hubitat", false) {
            private QuickInstallProgress progress;

            @Override
            public void run(@NotNull ProgressIndicator indicator) {
                indicator.setIndeterminate(true);
                progress = new QuickInstallProgress(project, details, indicator,
                        results -> showDialog(project, details, filePath, results));
                install(progress, details);
            }

            @Override
            public void onThrowable(@NotNull Throwable error) {
                log.error("installInBackground: {}", error.getMessage(), error);
                if (progress != null) progress.failed(error);
            }
        }.queue();
    }

    /**
     * remember the hub (default + dropdown list) and this file's app/driver type, and look up how to connect to the
     * hub (HTTPS, login)
     * NOTE: call on the EDT
     */
    private void saveSelection(DriverDetails details, String filePath) {
        HubitatSettingsState state = HubitatSettingsState.getInstance();
        if (state == null) {
            details.hubConfig = new HubConfig(details.hubIp);
            return;
        }
        state.useHub(details.hubIp);
        // a library is always known from its library(..) block - nothing to remember
        if (details.type != CodeType.LIBRARY) state.setPathToApp(filePath, details.type == CodeType.APP);
        details.hubConfig = state.hubConfig(details.hubIp);
    }

    /**
     * update (or install) the app/driver; runs on a background thread and reports through progress
     */
    private void install(InstallProgress progress, DriverDetails details) {
        if (details.hubConfig == null) details.hubConfig = new HubConfig(details.hubIp);
        HubConfig hub = details.hubConfig;
        // new session (cookie store) per install; the hub IP may have changed
        details.networkHelper = HubClient.newSession(hub);
        details.loggedIn = false;
        if (hub.loginEnabled() && !login(progress, details)) return;

        // get app/driver id from comments:
        // id: 1711
        // NOTE: reset on every attempt - an ID looked up on one hub is meaningless on another
        details.appId = null;
        String idStr = HubitatSource.parseComment(details.text, "id");
        if (TextUtils.notEmpty(idStr)) {
            int id = TextUtils.getNumberInt(idStr, 0);
            if (id > 0) details.appId = id;
        }

        if (details.appId == null) {
            // lookup existing app/driver by name/namespace
            log.debug("install: looking up ID: {}", GsonHelper.toJson(details));
            lookupAppId(progress, details);
        } else {
            log.debug("install: updating: {}", GsonHelper.toJson(details));
            updateApp(progress, details);
        }
    }

    /**
     * Hub Login Security: log in once per install (see HubClient.login)
     *
     * @return true if logged in
     */
    private boolean login(InstallProgress progress, DriverDetails details) {
        progress.addResult("\uD83D\uDD39 Logging in to the hub as " + details.hubConfig.username + "...");
        String error = HubClient.login(details.networkHelper, details.hubConfig);
        if (error != null) {
            progress.addResult("❌ " + error);
            progress.failed();
            return false;
        }
        details.loggedIn = true;
        return true;
    }

    /**
     * Determine if this is an app or device driver; strongest signal first:
     * 1. "type:" comment (user said so)
     * 2. the type last picked for this file (user said so in the dialog - otherwise a wrong code guess below
     *    could never be corrected)
     * 3. the code itself (metadata/capability = driver; page/section/mappings/app-only definition keys = app)
     * 4. file name or folder ("-app", "-driver", "-device", "drivers/") - a guess: quick install still shows the dialog
     */
    private void detectType(DriverDetails details, String definition, String filePath, HubitatSettingsState state) {
        // look for Hubitat header (optional):
        // hubitat start
        // hub: 192.168.0.200
        // type: app
        // id: 684
        // hubitat end
        details.type = CodeType.fromIsApp(AppTypeDetector.fromTypeComment(HubitatSource.parseComment(details.text, "type")));
        if (details.type != null) {
            log.debug("detectType: type comment: {}", details.type);
            return;
        }

        details.type = CodeType.fromIsApp(state != null ? state.getPathToApp(filePath) : null);
        if (details.type != null) {
            log.debug("detectType: cached: {} -> {}", filePath, details.type);
            return;
        }

        details.type = CodeType.fromIsApp(AppTypeDetector.fromSource(details.text, definition));
        if (details.type != null) return;

        details.type = CodeType.fromIsApp(AppTypeDetector.fromPath(filePath));
        details.typeGuessed = details.type != null;
    }

    private boolean installApp(InstallProgress progress, DriverDetails details) {
        // TODO: prompt user to confirm install of new app/driver
        // this could be a new app/driver; prompt user to install
//        String driverType = details.isApp ? "app" : "device driver";
//        int rc = Messages.showYesNoDialog(dialog,
//            "Existing " + driverType + " not found.\n\nInstall as new " + driverType + "?",
//            TITLE, Messages.getQuestionIcon());
//        if (rc != Messages.YES) return false;

        String baseUrl = details.hubConfig.baseUrl();
        String createUrl = baseUrl + details.type.createBase + "/create";
        // NOTE: this GET is what hands us the HUBSESSION cookie used by the POST below (unless logged in already)
        details.networkHelper.getRequest(createUrl, getHeaders(details));

        // install new app/driver/library
        // POST http://192.168.0.200/driver/saveOrUpdateJson
        // POST http://192.168.0.200/app/saveOrUpdateJson
        // POST http://192.168.0.200/library/saveOrUpdateJson
        String urlStr = baseUrl + details.type.createBase + "/saveOrUpdateJson";

        Map<String, String> headers = new HashMap<>();
        headers.put("Accept", "*/*");
        headers.put("Accept-Encoding", "gzip, deflate");
        headers.put("Accept-Language", "en-US,en;q=0.9");
        headers.put("Content-Type", "application/json; charset=UTF-8");
        headers.put("Origin", baseUrl);
        headers.put("Referer", createUrl);
        headers.put("User-Agent", "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36");

        InstallRequest request = new InstallRequest();
        request.source = details.text;
        // a library is created from its source alone: {"source": ".."}
        if (details.type == CodeType.LIBRARY) request.version = null;

        NetworkHelper.HttpResponse response = details.networkHelper.postRequest(urlStr, GsonHelper.toJson(request), headers);
        return handleResult(progress, details, response);
    }

    private boolean updateApp(InstallProgress progress, DriverDetails details) {
        progress.addResult("\uD83D\uDD39 Updating " + typeName(details) + " on Hubitat...");

        // POST /device/ideUpdate?id=885 HTTP/1.1
        String urlStr = details.hubConfig.baseUrl() + details.type.updatePath + "?id=" + details.appId;
        Map<String, String> headers = getHeaders(details);
        NetworkHelper.HttpResponse response = details.networkHelper.postRequest(urlStr, details.text, headers);
        return handleResult(progress, details, response);
    }

    private boolean handleResult(InstallProgress progress, DriverDetails details, NetworkHelper.HttpResponse response) {
        if (response.status != 200) {
            showError(progress, details, response);
            return false;
        }
        InstallResult result = GsonHelper.fromJson(response.body, InstallResult.class);
        if (result == null || !result.success) {
            String errorMsg = (result == null) ? "Unknown error" : result.message;
            progress.addResult("❌ Error: " + errorMsg);
            progress.failed();
            return false;
        }

        progress.addResult("✅ Success!");
        progress.done();
        // the hub is reachable: a good time to fetch its API docs (no-op if done recently)
        HubDocsService.getInstance().refresh(false);
        return true;
    }

    /**
     * Lookup app/driver ID by name/namespace
     *
     * @return true if found or not found (but no error), false on error
     */
    private boolean lookupAppId(InstallProgress progress, DriverDetails details) {
        // http://192.168.0.200/hub2/userDeviceTypes
        // http://192.168.0.200/hub2/userAppTypes
        // http://192.168.0.200/hub2/userLibraries
        String urlStr = details.hubConfig.baseUrl() + details.type.listPath;

        String type = typeName(details);
        progress.addResult("\uD83D\uDD39 Looking up " + type + " ID for \"" + details.name + "\"...");

        Map<String, String> headers = getHeaders(details);
        NetworkHelper.HttpResponse response = details.networkHelper.getRequest(urlStr, headers);
        if (response.status != 200) {
            showError(progress, details, response);
            return false;
        }

        List<UserDeviceType> deviceTypeList = GsonHelper.stringToList(response.body, UserDeviceType.class);
        //     {
        //        "id": 884,
        //        "name": "Dropbox Album",
        //        "namespace": "jpage4500",
        //        "oauth": "enabled",
        //        "lastModified": "2025-06-12T18:39:52+0000",
        //        "usedBy": []
        //    },
        for (UserDeviceType deviceType : deviceTypeList) {
            if (TextUtils.equals(deviceType.name, details.name) &&
                    TextUtils.equals(deviceType.namespace, details.namespace)) {
                progress.addResult("\uD83D\uDD39 Found " + type + " ID: " + deviceType.id);
                log.info("lookupAppId: FOUND: {}", GsonHelper.toJson(deviceType));
                details.appId = deviceType.id;
                updateApp(progress, details);
                return true;
            } {
                log.trace("lookupAppId: no match: {}", GsonHelper.toJson(deviceType));
            }
        }
        progress.addResult("❌ \"" + details.name + "\" not found");
        log.error("lookupAppId: NOT_FOUND: results:{}, {}", deviceTypeList.size(), GsonHelper.toJson(details));

        progress.addResult("\uD83D\uDD39 Installing " + type + " on Hubitat...");
        installApp(progress, details);
        return true;
    }

    private String typeName(DriverDetails details) {
        return details.type.label;
    }

    private void showError(InstallProgress progress, DriverDetails details, NetworkHelper.HttpResponse response) {
        String error;
        if (response.status >= 300 && response.status < 400) {
            // a redirect (to the login page) instead of an answer: Hub Login Security
            String hub = details.hubConfig != null ? details.hubConfig.address : details.hubIp;
            error = details.loggedIn
                    ? "The hub asked to log in again (HTTP " + response.status + ")"
                    : "The hub wants a login (HTTP " + response.status + "): if Hub Login Security is on, add the " +
                    "user name and password for " + hub + " in Settings → Tools → Hubitat";
        } else {
            // NOTE: body is null when the hub replies with no content
            error = TextUtils.notEmpty(response.body) ? response.body : "HTTP " + response.status;
        }
        progress.addResult("❌ " + error);
        progress.failed();
    }

    private Map<String, String> getHeaders(DriverDetails details) {
        Map<String, String> headers = new HashMap<>();
        // NOTE: the body is sent as UTF-8 (NetworkHelper); saying otherwise garbles any non-ASCII character (°, é, emoji)
        headers.put("Content-Type", "text/plain; charset=UTF-8");
        headers.put("Origin", details.hubConfig.baseUrl());
        headers.put("User-Agent", "Apache-HttpClient/4.5.14 (Java/21.0.8)");
        headers.put("Accept-Encoding", "gzip,deflate");
        return headers;
    }

    private void showWarning(Project project, String message) {
        if (ApplicationManager.getApplication().isDispatchThread()) {
            Messages.showWarningDialog(project, message, HubitatAction.TITLE);
        } else {
            ApplicationManager.getApplication().invokeLater(() -> showWarning(project, message));
        }
    }

}
