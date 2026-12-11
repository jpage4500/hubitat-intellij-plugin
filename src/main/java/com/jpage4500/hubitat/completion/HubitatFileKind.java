package com.jpage4500.hubitat.completion;

import com.intellij.openapi.vfs.VirtualFile;
import com.intellij.psi.PsiFile;
import com.intellij.psi.util.CachedValueProvider;
import com.intellij.psi.util.CachedValuesManager;
import com.jpage4500.hubitat.AppTypeDetector;
import com.jpage4500.hubitat.HubitatSource;
import com.jpage4500.hubitat.settings.HubitatSettingsState;
import org.jetbrains.plugins.groovy.lang.psi.GroovyFile;

import java.util.List;

/**
 * Is a Groovy file a Hubitat app, driver, or neither - decides which stub API classes it gets.
 * Cached per file until its text changes.
 */
public enum HubitatFileKind {
    NONE(List.of()),
    DRIVER(List.of(HubitatStubs.COMMON_API, HubitatStubs.DRIVER_API)),
    APP(List.of(HubitatStubs.COMMON_API, HubitatStubs.APP_API)),
    /** has a definition(..) but can't tell which, or a library: offer both rather than flag valid code */
    UNKNOWN(List.of(HubitatStubs.COMMON_API, HubitatStubs.DRIVER_API, HubitatStubs.APP_API));

    /** fully qualified names of the stub classes whose members the file can use without an import */
    public final List<String> apiClasses;

    HubitatFileKind(List<String> apiClasses) {
        this.apiClasses = apiClasses;
    }

    /** NONE for every file when code completion is turned off in settings */
    public static HubitatFileKind of(PsiFile file) {
        if (!(file instanceof GroovyFile) || !HubitatSettingsState.codeCompletionEnabled()) return NONE;
        // completion runs on a copy of the file
        PsiFile original = file.getOriginalFile();
        return CachedValuesManager.getCachedValue(original,
                () -> CachedValueProvider.Result.create(detect(original), original,
                        HubitatSettingsState.CODE_COMPLETION_TRACKER));
    }

    private static HubitatFileKind detect(PsiFile file) {
        String text = file.getText();
        String definition = HubitatSource.parseDefinition(text);
        if (definition == null) {
            // a library's code ends up in apps and drivers alike: offer both APIs
            return HubitatSource.parseLibrary(text) != null ? UNKNOWN : NONE;
        }
        VirtualFile vFile = file.getVirtualFile();
        String path = vFile != null ? vFile.getPath() : null;
        // same order as the installer: type comment, then the user's last pick, then code and path heuristics
        Boolean isApp = AppTypeDetector.fromTypeComment(HubitatSource.parseComment(text, "type"));
        if (isApp == null && path != null) {
            HubitatSettingsState state = HubitatSettingsState.getInstance();
            if (state != null) isApp = state.getPathToApp(path);
        }
        if (isApp == null) isApp = AppTypeDetector.detect(text, definition, path);
        if (isApp == null) return UNKNOWN;
        return isApp ? APP : DRIVER;
    }
}
