package com.jpage4500.hubitat.settings;

import com.intellij.openapi.project.Project;
import com.intellij.openapi.project.ProjectManager;
import com.jpage4500.hubitat.completion.HubitatStubsLoader;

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
        for (Project project : ProjectManager.getInstance().getOpenProjects()) {
            if (!project.isDisposed()) HubitatStubsLoader.settingChanged(project, enabled);
        }
    }
}
