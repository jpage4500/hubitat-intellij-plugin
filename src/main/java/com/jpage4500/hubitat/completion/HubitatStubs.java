package com.jpage4500.hubitat.completion;

import com.intellij.openapi.vfs.VfsUtil;
import com.intellij.openapi.vfs.VirtualFile;
import com.intellij.psi.search.GlobalSearchScope;
import com.intellij.psi.search.NonClasspathDirectoriesScope;
import com.jpage4500.hubitat.settings.HubitatSettingsState;

import java.net.URL;
import java.util.ArrayList;
import java.util.List;

/**
 * The Hubitat API stubs bundled in the plugin jar (src/stubs/java, copied to /hubitat-stubs by the build).
 * <p>
 * They ship as .java source, not classes: IntelliJ reads them for resolve/completion and shows their Javadoc,
 * nothing ever compiles or runs them, and being outside the package root they can't be loaded by the plugin's
 * class loader.
 */
public final class HubitatStubs {
    private static final String RESOURCE_ROOT = "/hubitat-stubs";

    public static final String LIBRARY_NAME = "Hubitat API (stubs)";
    public static final String LIBRARY_ID = "hubitat-stubs";

    public static final String COMMON_API = "com.jpage4500.hubitat.stubs.CommonApi";
    public static final String DRIVER_API = "com.jpage4500.hubitat.stubs.DriverApi";
    public static final String APP_API = "com.jpage4500.hubitat.stubs.AppApi";

    /** the plugin's own API classes: members only, never imported by a user */
    private static final String API_PACKAGE = "com.jpage4500.hubitat.stubs";

    private static volatile VirtualFile root;
    private static volatile List<String> importableClasses;

    private HubitatStubs() {
    }

    /**
     * the stubs folder, or null when code completion is turned off in settings: everything that offers the stubs
     * (library, class finder, short names, scope) goes through this
     */
    public static VirtualFile getRoot() {
        return HubitatSettingsState.codeCompletionEnabled() ? getBundledRoot() : null;
    }

    /** the stubs folder (inside the plugin jar) whether or not completion is on, or null if it's missing */
    public static VirtualFile getBundledRoot() {
        VirtualFile result = root;
        if (result == null || !result.isValid()) {
            URL url = HubitatStubs.class.getResource(RESOURCE_ROOT);
            result = url != null ? VfsUtil.findFileByURL(url) : null;
            root = result;
        }
        return result;
    }

    /**
     * fully qualified names of the stub classes a user can import (hubitat.device.HubAction, ..), not the API
     * classes. Listed once: the stubs can't change while the plugin is loaded
     */
    public static List<String> importableClasses() {
        if (!HubitatSettingsState.codeCompletionEnabled()) return List.of();
        List<String> result = importableClasses;
        if (result == null) {
            result = new ArrayList<>();
            VirtualFile stubsRoot = getBundledRoot();
            if (stubsRoot != null) collectClasses(stubsRoot, "", result);
            importableClasses = result = List.copyOf(result);
        }
        return result;
    }

    private static void collectClasses(VirtualFile dir, String packageName, List<String> result) {
        if (packageName.equals(API_PACKAGE)) return;
        for (VirtualFile child : dir.getChildren()) {
            String name = child.getNameWithoutExtension();
            if (child.isDirectory()) {
                collectClasses(child, packageName.isEmpty() ? child.getName() : packageName + "." + child.getName(), result);
            } else if ("java".equals(child.getExtension()) && !name.equals("package-info")) {
                result.add(packageName.isEmpty() ? name : packageName + "." + name);
            }
        }
    }

    /** search scope covering just the stubs */
    public static GlobalSearchScope scope() {
        VirtualFile stubsRoot = getRoot();
        return stubsRoot != null ? NonClasspathDirectoriesScope.compose(List.of(stubsRoot)) : GlobalSearchScope.EMPTY_SCOPE;
    }
}
