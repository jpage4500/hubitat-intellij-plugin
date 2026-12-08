package com.jpage4500.hubitat.settings;

import com.intellij.codeInsight.daemon.DaemonCodeAnalyzer;
import com.intellij.openapi.application.WriteAction;
import com.intellij.openapi.project.Project;
import com.intellij.openapi.project.ProjectManager;
import com.intellij.openapi.roots.AdditionalLibraryRootsListener;
import com.intellij.openapi.vfs.VirtualFile;
import com.intellij.psi.PsiManager;
import com.jpage4500.hubitat.completion.HubitatStubs;

import java.util.List;

/**
 * Applies the code completion setting to open projects without a restart.
 * <p>
 * NOTE: platform APIs only - this runs in IDEs without the Groovy plugin too (where the toggle does nothing)
 */
final class CodeCompletionRefresh {
    private CodeCompletionRefresh() {
    }

    /** must be called on the EDT (it is: from Settings → Apply) */
    static void refreshOpenProjects(boolean enabled) {
        VirtualFile root = HubitatStubs.getBundledRoot();
        List<VirtualFile> roots = root != null ? List.of(root) : List.of();
        for (Project project : ProjectManager.getInstance().getOpenProjects()) {
            if (project.isDisposed()) continue;
            // add/remove "Hubitat API (stubs)" under External Libraries
            if (!roots.isEmpty()) {
                WriteAction.run(() -> AdditionalLibraryRootsListener.fireAdditionalLibraryChanged(project,
                        HubitatStubs.LIBRARY_NAME, enabled ? List.of() : roots, enabled ? roots : List.of(),
                        HubitatStubs.LIBRARY_ID));
            }
            // resolve results and resolve scopes are cached; then re-highlight open editors
            PsiManager.getInstance(project).dropPsiCaches();
            DaemonCodeAnalyzer.getInstance(project).restart();
        }
    }
}
