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
import com.jpage4500.hubitat.models.InstallRequest;
import com.jpage4500.hubitat.models.InstallResult;
import com.jpage4500.hubitat.models.UserDeviceType;
import com.jpage4500.hubitat.settings.HubitatInstallDialog;
import com.jpage4500.hubitat.settings.HubitatSettingsState;
import com.jpage4500.hubitat.utils.ExcludeFromSerialization;
import com.jpage4500.hubitat.utils.GroovyText;
import com.jpage4500.hubitat.utils.GsonHelper;
import com.jpage4500.hubitat.utils.NetworkHelper;
import com.jpage4500.hubitat.utils.TextUtils;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class HubitatAction extends AnAction {
    private static final Logger log = LoggerFactory.getLogger(HubitatAction.class);

    private static final String TITLE = "Hubitat Plugin";

    /** longest value parseValue() will accept (name, namespace, ip, id, ..) */
    private static final int MAX_VALUE_LENGTH = 256;

    /** matches "definition(" and "definition (" - the app/driver header block */
    private static final Pattern DEFINITION_PATTERN = Pattern.compile("\\bdefinition\\s*\\(");

    /** cache of key -> pattern used by parseValue() */
    private static final Map<String, Pattern> keyPatternMap = new ConcurrentHashMap<>();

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
        public String hubIp;
        public Boolean isApp;
        /** true = isApp is only a guess from the file name/folder: quick install still asks */
        public boolean isAppGuessed;
        public Integer appId;
        @ExcludeFromSerialization
        public String text;
        // NOTE: not shared between runs - the HUBSESSION cookie is tied to a single hub
        @ExcludeFromSerialization
        public NetworkHelper networkHelper;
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

        // check if this looks like a Hubitat app/driver
        // definition(name: "File Manager Device", namespace: "jpage4500", author: "Joe Page") {
        String definition = parseDefinition(details.text);
        if (definition == null) {
            log.error("actionPerformed: invalid app/driver file");
            showWarning(project, "This does not appear to be a Hubitat app or device driver (missing definition).");
            return;
        }

        // NOTE: only look *inside* definition(..) - files often contain unrelated "name:" values
        // eg: @Field static final Map APPS = ["com.netflix.ninja": [name: "Netflix"], ..]
        details.name = parseValue(definition, "name");
        details.namespace = parseValue(definition, "namespace");
        if (TextUtils.isEmptyAny(details.name, details.namespace)) {
            showWarning(project, "This does not appear to be a Hubitat app or device driver (missing name/namespace).");
            return;
        }

        // get hub IP from comments:
        // hub: 192.168.0.200
        details.hubIp = parseComment(details.text, "hub");

        HubitatSettingsState state = HubitatSettingsState.getInstance();
        // if IP address not specified, use saved IP address
        if (TextUtils.isEmpty(details.hubIp) && state != null) {
            details.hubIp = state.hubIp;
            if (!TextUtils.isEmpty(details.hubIp)) log.debug("actionPerformed: cached IP: {}", details.hubIp);
        }

        detectType(details, definition, filePath, state);

        // quick install: nothing to ask the user - skip the dialog
        if (quickInstall && details.isApp != null && !details.isAppGuessed && TextUtils.isValidIp(details.hubIp)) {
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
        HubitatInstallDialog dialog = new HubitatInstallDialog(project, hubs, details.hubIp, details.isApp);
        if (TextUtils.notEmpty(results)) dialog.setResult(results);
        dialog.setListener((selectedIp, selectedIsApp) -> {
            if (selectedIsApp == null) {
                dialog.addResult("Select an app/driver type to continue");
                log.warn("app/driver not selected ");
                return false;
            } else if (!TextUtils.isValidIp(selectedIp)) {
                dialog.addResult("Invalid IP address");
                log.warn("Invalid IP address: {}", selectedIp);
                return false;
            }
            details.hubIp = selectedIp;
            details.isApp = selectedIsApp;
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
     * remember the hub (default + dropdown list) and this file's app/driver type
     * NOTE: call on the EDT
     */
    private void saveSelection(DriverDetails details, String filePath) {
        HubitatSettingsState state = HubitatSettingsState.getInstance();
        if (state == null) return;
        state.useHub(details.hubIp);
        state.setPathToApp(filePath, details.isApp);
    }

    /**
     * update (or install) the app/driver; runs on a background thread and reports through progress
     */
    private void install(InstallProgress progress, DriverDetails details) {
        // new session (cookie store) per install; the hub IP may have changed
        details.networkHelper = new NetworkHelper();

        // get app/driver id from comments:
        // id: 1711
        // NOTE: reset on every attempt - an ID looked up on one hub is meaningless on another
        details.appId = null;
        String idStr = parseComment(details.text, "id");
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
        details.isApp = AppTypeDetector.fromTypeComment(parseComment(details.text, "type"));
        if (details.isApp != null) {
            log.debug("detectType: type comment: {}", details.isApp);
            return;
        }

        details.isApp = state != null ? state.getPathToApp(filePath) : null;
        if (details.isApp != null) {
            log.debug("detectType: cached: {} -> {}", filePath, details.isApp);
            return;
        }

        details.isApp = AppTypeDetector.fromSource(details.text, definition);
        if (details.isApp != null) return;

        details.isApp = AppTypeDetector.fromPath(filePath);
        details.isAppGuessed = details.isApp != null;
    }

    private boolean installApp(InstallProgress progress, DriverDetails details) {
        // TODO: prompt user to confirm install of new app/driver
        // this could be a new app/driver; prompt user to install
//        String driverType = details.isApp ? "app" : "device driver";
//        int rc = Messages.showYesNoDialog(dialog,
//            "Existing " + driverType + " not found.\n\nInstall as new " + driverType + "?",
//            TITLE, Messages.getQuestionIcon());
//        if (rc != Messages.YES) return false;

        String type = details.isApp ? "/app" : "/driver";
        String createUrl = "http://" + details.hubIp + type + "/create";
        // NOTE: this GET is what hands us the HUBSESSION cookie used by the POST below
        details.networkHelper.getRequest(createUrl, getHeaders(details));

        // install new app/driver
        // POST http://192.168.0.200/driver/saveOrUpdateJson
        // POST http://192.168.0.200/app/saveOrUpdateJson
        String urlStr = "http://" + details.hubIp + type + "/saveOrUpdateJson";

        Map<String, String> headers = new HashMap<>();
        headers.put("Accept", "*/*");
        headers.put("Accept-Encoding", "gzip, deflate");
        headers.put("Accept-Language", "en-US,en;q=0.9");
        headers.put("Content-Type", "application/json");
        headers.put("Host", details.hubIp);
        headers.put("Origin", "http://" + details.hubIp);
        headers.put("Referer", createUrl);
        headers.put("User-Agent", "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36");

        InstallRequest request = new InstallRequest();
        request.source = details.text;

        NetworkHelper.HttpResponse response = details.networkHelper.postRequest(urlStr, GsonHelper.toJson(request), headers);
        return handleResult(progress, response);
    }

    private boolean updateApp(InstallProgress progress, DriverDetails details) {
        String type = details.isApp ? "/app" : "/device";
        progress.addResult("\uD83D\uDD39 Updating " + typeName(details) + " on Hubitat...");

        // POST /device/ideUpdate?id=885 HTTP/1.1
        String urlStr = "http://" + details.hubIp + type + "/ideUpdate?id=" + details.appId;
        Map<String, String> headers = getHeaders(details);
        NetworkHelper.HttpResponse response = details.networkHelper.postRequest(urlStr, details.text, headers);
        return handleResult(progress, response);
    }

    private boolean handleResult(InstallProgress progress, NetworkHelper.HttpResponse response) {
        if (response.status != 200) {
            showError(progress, response);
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
        String urlStr = "http://" + details.hubIp + "/hub2/" + (details.isApp ? "userAppTypes" : "userDeviceTypes");

        String type = typeName(details);
        progress.addResult("\uD83D\uDD39 Looking up " + type + " ID for \"" + details.name + "\"...");

        Map<String, String> headers = getHeaders(details);
        NetworkHelper.HttpResponse response = details.networkHelper.getRequest(urlStr, headers);
        if (response.status != 200) {
            showError(progress, response);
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
        return details.isApp ? "app" : "driver";
    }

    private void showError(InstallProgress progress, NetworkHelper.HttpResponse response) {
        // NOTE: body is null when the hub replies with no content (eg. a 302 redirect to the login page)
        String error = TextUtils.notEmpty(response.body) ? response.body : "HTTP " + response.status;
        progress.addResult("❌ " + error);
        progress.failed();
    }

    private Map<String, String> getHeaders(DriverDetails details) {
        Map<String, String> headers = new HashMap<>();
        headers.put("Content-Type", "text/plain; charset=ISO-8859-1");
        headers.put("Origin", "http://" + details.hubIp);
        headers.put("Host", details.hubIp + ":8080");
        headers.put("User-Agent", "Apache-HttpClient/4.5.14 (Java/21.0.8)");
        headers.put("Accept-Encoding", "gzip,deflate");
        return headers;
    }

    /**
     * Find the contents of the definition(..) block - both apps and drivers have one:
     * <p>
     * metadata { definition(name: "x", namespace: "y") { .. } }   <- driver
     * definition(name: "x", namespace: "y")                       <- app
     *
     * NOTE: comments are ignored - both a commented-out definition(..) above the real one and a commented-out
     * "// name: .." line inside it
     *
     * @return text *between* the parenthesis (comments blanked out) or null if not found
     */
    private String parseDefinition(String text) {
        if (TextUtils.isEmpty(text)) return null;
        // both are the same length as text, so indexes line up:
        // - code: no comments or string contents - where "definition(" and "name:" are real code
        // - source: no comments, strings intact - what parseValue() reads the values from
        String code = GroovyText.blankComments(text, true);
        String source = GroovyText.blankComments(text, false);
        Matcher matcher = DEFINITION_PATTERN.matcher(code);
        while (matcher.find()) {
            // matcher ends on the '(' itself
            int openIndex = matcher.end() - 1;
            int closeIndex = findClosingParen(code, openIndex);
            if (closeIndex < 0) continue;
            // skip any definition(..) that doesn't declare a name (eg. a helper method named definition)
            if (keyPattern("name").matcher(code.substring(openIndex + 1, closeIndex)).find()) {
                return source.substring(openIndex + 1, closeIndex);
            }
        }
        log.debug("parseDefinition: not found");
        return null;
    }

    /**
     * @param code source with comments and string contents blanked (GroovyText.blankComments) - so every paren
     *             left is real code and quotes don't need tracking
     * @return index of the ')' matching the '(' at openIndex or -1
     */
    private static int findClosingParen(String code, int openIndex) {
        int depth = 0;
        for (int i = openIndex; i < code.length(); i++) {
            char c = code.charAt(i);
            if (c == '(') {
                depth++;
            } else if (c == ')') {
                depth--;
                if (depth == 0) return i;
            }
        }
        return -1;
    }

    /**
     * Look up a value the user added in a comment (hub, type, id):
     * <p>
     * // hubitat start
     * // hub: 192.168.0.200
     * // type: device
     * // id: 1782
     * // hubitat end
     * <p>
     * NOTE: only comments are searched so we never pick up a value from code (eg. "[id: 5]")
     */
    private String parseComment(String text, String key) {
        if (TextUtils.isEmpty(text)) return null;

        // prefer the "hubitat start/end" block when it exists
        int startIndex = TextUtils.indexOf(text, "hubitat start");
        if (startIndex >= 0) {
            int endIndex = text.indexOf("hubitat end", startIndex);
            if (endIndex < 0) endIndex = text.length();
            return parseValue(text.substring(startIndex, endIndex), key);
        }

        for (String line : text.split("\n")) {
            String trimmed = line.trim();
            if (!TextUtils.startsWithAny(trimmed, false, "//", "*", "/*")) continue;
            String value = parseValue(trimmed, key);
            if (value != null) return value;
        }
        log.debug("parseComment: key not found: {}", key);
        return null;
    }

    /**
     * Find "key: value" within the given text; handles quoted and unquoted values
     * <p>
     * name: "File Manager Device",   ->  File Manager Device
     * name: 'go2rtc',                ->  go2rtc
     * // id: 1782                    ->  1782
     *
     * @param text scope to search - NOT the entire file (see parseDefinition/parseComment)
     */
    private String parseValue(String text, String key) {
        if (TextUtils.isEmpty(text)) return null;
        Matcher matcher = keyPattern(key).matcher(text);
        while (matcher.find()) {
            String value = matcher.group(1);
            if (value == null) continue;
            value = value.trim();
            // remove surrounding quotes
            if (value.length() >= 2 && (value.charAt(0) == '\"' || value.charAt(0) == '\'')) {
                value = value.substring(1, value.length() - 1).trim();
            }
            if (TextUtils.isEmpty(value)) continue;
            if (value.length() > MAX_VALUE_LENGTH) {
                log.error("parseValue: {} exceeded max length: {}", key, value.length());
                return null;
            }
            log.debug("parseValue: {} = \"{}\"", key, value);
            return value;
        }
        log.debug("parseValue: key not found: {}", key);
        return null;
    }

    /**
     * matches: <key>: "value" | 'value' | value
     * NOTE: the lookbehind stops "name" from matching "fileName:" or "displayName:"
     */
    private static Pattern keyPattern(String key) {
        return keyPatternMap.computeIfAbsent(key, k -> Pattern.compile(
                "(?<![A-Za-z0-9_])" + Pattern.quote(k) + "\\s*:[ \\t]*(\"[^\"]*\"|'[^']*'|[^,)\\r\\n]*)"));
    }

    private void showWarning(Project project, String message) {
        if (ApplicationManager.getApplication().isDispatchThread()) {
            Messages.showWarningDialog(project, message, HubitatAction.TITLE);
        } else {
            ApplicationManager.getApplication().invokeLater(() -> showWarning(project, message));
        }
    }

}
