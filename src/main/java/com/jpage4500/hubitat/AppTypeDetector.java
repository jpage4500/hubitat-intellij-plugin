package com.jpage4500.hubitat;

import com.jpage4500.hubitat.utils.GroovyText;
import com.jpage4500.hubitat.utils.TextUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.regex.Pattern;

/**
 * Decides whether a Hubitat source file is an app or a device driver.
 * <p>
 * Every method returns true = app, false = device driver, null = can't tell. Pure text functions (no IntelliJ
 * classes) so they can be run against sample files outside the IDE.
 */
public final class AppTypeDetector {
    private static final Logger log = LoggerFactory.getLogger(AppTypeDetector.class);

    /**
     * driver-only code: metadata { .. }, capability "Switch"
     * NOTE: run against code only (see GroovyText.blankComments) - an app's header comment saying it works with
     * any device that has capability "Switch" must not make it a driver
     */
    private static final Pattern DRIVER_PATTERN = Pattern.compile("\\bmetadata\\s*\\{|\\bcapability\\s+[\"']");

    /**
     * app code: page(..), dynamicPage(..), section(..), mappings { .. }
     * NOTE: must be anchored - a bare "page" substring matches namespaces like "jpage4500"
     * NOTE: drivers can use section(..) in preferences too, so this is only checked after DRIVER_PATTERN
     */
    private static final Pattern APP_PATTERN =
            Pattern.compile("\\b(?:dynamicP|p)age\\s*\\(|\\bsection\\s*[({\"']|\\bmappings\\s*\\{");

    /**
     * definition(..) keys that only apps use (often with an empty value, eg: iconUrl: "")
     * NOTE: drivers copy-paste these too (category/iconUrl seen in real drivers) - only safe as the last check, after
     * DRIVER_PATTERN, since every driver has a metadata { .. } block
     */
    private static final Pattern APP_DEFINITION_PATTERN = Pattern.compile(
            "(?<![A-Za-z0-9_])(?:category|iconUrl|iconX2Url|iconX3Url|singleInstance|installOnOpen|parent|oauth)\\s*:");

    /** splits a file/folder name into words: "my-hub_app.groovy" and "MyHubApp" -> my, hub, app */
    private static final Pattern NAME_SPLIT_PATTERN = Pattern.compile("[^A-Za-z0-9]+|(?<=[a-z0-9])(?=[A-Z])");

    private AppTypeDetector() {
    }

    /**
     * every check in order, without the user's remembered pick (see HubitatAction.detectType): type comment, then
     * the code, then the path
     *
     * @param definition contents of definition(..), from parseDefinition()
     */
    public static Boolean detect(String text, String definition, String filePath) {
        Boolean isApp = fromTypeComment(HubitatSource.parseComment(text, "type"));
        if (isApp == null) isApp = fromSource(text, definition);
        if (isApp == null) isApp = fromPath(filePath);
        return isApp;
    }

    /**
     * the user's own "type:" comment value: app, device, driver
     */
    public static Boolean fromTypeComment(String type) {
        if (TextUtils.isEmpty(type)) return null;
        if (TextUtils.equalsIgnoreCaseAny(type, "app", "application")) return true;
        if (TextUtils.equalsIgnoreCaseAny(type, "device", "driver", "device driver")) return false;
        log.warn("fromTypeComment: unknown type: {}", type);
        return null;
    }

    /**
     * look at the code itself (comments and string contents ignored)
     *
     * @param text       entire file
     * @param definition contents of definition(..), from parseDefinition()
     */
    public static Boolean fromSource(String text, String definition) {
        String code = GroovyText.blankComments(text, true);
        if (DRIVER_PATTERN.matcher(code).find()) {
            log.debug("fromSource: driver (metadata/capability)");
            return false;
        } else if (APP_PATTERN.matcher(code).find()) {
            log.debug("fromSource: app (page/section/mappings)");
            return true;
        } else if (APP_DEFINITION_PATTERN.matcher(GroovyText.blankComments(definition, true)).find()) {
            log.debug("fromSource: app (definition keys)");
            return true;
        }
        return null;
    }

    /**
     * guess from the file name, then its folder: "go2rtc-app.groovy", "file-manager-device.groovy", "drivers/x.groovy"
     * NOTE: whole words only - "appliance", "whatsapp" and "AppleTV" are not apps
     */
    public static Boolean fromPath(String filePath) {
        if (TextUtils.isEmpty(filePath)) return null;
        String[] parts = filePath.split("[/\\\\]");
        // file name first, then the folder it's in
        for (int i = parts.length - 1; i >= Math.max(0, parts.length - 2); i--) {
            String name = parts[i];
            if (i == parts.length - 1) {
                int dot = name.lastIndexOf('.');
                if (dot > 0) name = name.substring(0, dot);
            }
            Boolean isApp = fromName(name);
            if (isApp != null) {
                log.debug("fromPath: {} -> {}", parts[i], isApp ? "app" : "driver");
                return isApp;
            }
        }
        return null;
    }

    /**
     * @return type of the last type-word in the name, so "device-manager-app" is an app
     */
    private static Boolean fromName(String name) {
        Boolean isApp = null;
        for (String word : NAME_SPLIT_PATTERN.split(name)) {
            if (TextUtils.equalsIgnoreCaseAny(word, "app", "apps")) isApp = true;
            else if (TextUtils.equalsIgnoreCaseAny(word, "driver", "drivers", "device", "devices")) isApp = false;
        }
        return isApp;
    }
}
