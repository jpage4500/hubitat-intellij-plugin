package com.jpage4500.hubitat.completion;

import com.intellij.openapi.application.ApplicationManager;
import com.intellij.openapi.application.WriteAction;
import com.intellij.openapi.components.Service;
import com.intellij.openapi.project.Project;
import com.intellij.openapi.roots.AdditionalLibraryRootsListener;
import com.intellij.openapi.vfs.VirtualFile;
import com.intellij.psi.PsiManager;
import com.intellij.util.FileContentUtil;
import com.jpage4500.hubitat.settings.HubitatSettingsState;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.TestOnly;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * Turns the stubs on for a project the first time a Hubitat file is opened in it, so the plugin costs nothing in
 * other projects: no library, nothing to index, no Hubitat classes in completion.
 * <p>
 * NOTE: platform APIs only - the settings use this in IDEs without the Groovy plugin too
 */
@Service(Service.Level.PROJECT)
public final class HubitatStubsLoader {
    private static final Logger log = LoggerFactory.getLogger(HubitatStubsLoader.class);
    /** after a failure (disk full..): activate() is called for every highlighting pass, don't try each time */
    private static final long RETRY_AFTER_MS = 60 * 1000;

    private final Project project;
    private final AtomicBoolean loading = new AtomicBoolean();
    private volatile boolean active;
    private volatile long failedAt;

    public HubitatStubsLoader(Project project) {
        this.project = project;
    }

    public static HubitatStubsLoader getInstance(@NotNull Project project) {
        return project.getService(HubitatStubsLoader.class);
    }

    /** has a Hubitat file been opened in this project? */
    static boolean isActive(@NotNull Project project) {
        HubitatStubsLoader loader = project.getServiceIfCreated(HubitatStubsLoader.class);
        return loader != null && loader.active;
    }

    /** a Hubitat file is open: load the stubs in the background, unless they are already. Any thread, cheap */
    public void activate() {
        if (!HubitatSettingsState.codeCompletionEnabled()) return;
        if (active && HubitatStubs.getLoadedRoot() != null) return;
        if (failedAt != 0 && System.currentTimeMillis() - failedAt < RETRY_AFTER_MS) return;
        if (!loading.compareAndSet(false, true)) return;
        ApplicationManager.getApplication().executeOnPooledThread(() -> {
            try {
                VirtualFile root = HubitatStubs.load();
                ApplicationManager.getApplication().invokeLater(() -> {
                    try {
                        show(root);
                    } finally {
                        loading.set(false);
                    }
                }, project.getDisposed());
            } catch (Exception e) {
                log.warn("activate: can't load the Hubitat API stubs: {}", e.getMessage());
                failedAt = System.currentTimeMillis();
                loading.set(false);
            }
        });
    }

    /** on the EDT */
    private void show(VirtualFile root) {
        active = true;
        failedAt = 0;
        // turned off in settings while loading: turning it back on shows them
        if (HubitatSettingsState.codeCompletionEnabled()) refresh(true, root);
    }

    /** the code completion setting changed: applies it to this project. On the EDT */
    public static void settingChanged(@NotNull Project project, boolean enabled) {
        VirtualFile root = isActive(project) ? HubitatStubs.getLoadedRoot() : null;
        getInstance(project).refresh(enabled, root);
    }

    /** adds or removes the stubs library (if root isn't null) and re-highlights */
    private void refresh(boolean enabled, VirtualFile root) {
        // "Hubitat API (stubs)" under External Libraries
        if (root != null) {
            List<VirtualFile> roots = List.of(root);
            WriteAction.run(() -> AdditionalLibraryRootsListener.fireAdditionalLibraryChanged(project,
                    HubitatStubs.LIBRARY_NAME, enabled ? List.of() : roots, enabled ? roots : List.of(),
                    HubitatStubs.LIBRARY_ID));
        }
        // resolve results and resolve scopes are cached; then re-highlight open editors by reparsing them
        // (not DaemonCodeAnalyzer.restart(): deprecated in 2025.3+, and its replacement isn't in 233)
        PsiManager.getInstance(project).dropPsiCaches();
        FileContentUtil.reparseFiles(project, List.of(), true);
    }

    /** back to how a project starts, before any Hubitat file is opened */
    @TestOnly
    void deactivateForTest() {
        VirtualFile root = active ? HubitatStubs.getLoadedRoot() : null;
        active = false;
        refresh(false, root);
    }
}
