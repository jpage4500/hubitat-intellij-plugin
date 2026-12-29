package com.jpage4500.hubitat.completion;

import com.intellij.openapi.fileEditor.FileEditorManager;
import com.intellij.openapi.project.Project;
import com.intellij.openapi.vfs.VirtualFile;
import com.intellij.psi.PsiFile;
import com.intellij.psi.PsiManager;
import com.intellij.psi.ResolveScopeEnlarger;
import com.intellij.psi.search.SearchScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * Lets a Hubitat file see the stubs, so "import hubitat.device.HubAction" resolves. Other files don't get them.
 */
public class HubitatResolveScopeEnlarger extends ResolveScopeEnlarger {
    @Override
    public @Nullable SearchScope getAdditionalResolveScope(@NotNull VirtualFile file, @NotNull Project project) {
        if (!"groovy".equalsIgnoreCase(file.getExtension())) return null;
        PsiFile psiFile = PsiManager.getInstance(project).findFile(file);
        if (psiFile == null || HubitatFileKind.of(psiFile) == HubitatFileKind.NONE) return null;
        // normally done when the file was opened (HubDocsPreloader); not when it only became a Hubitat file since
        if (HubitatStubs.getRoot(project) == null && FileEditorManager.getInstance(project).isFileOpen(file)) {
            HubitatStubsLoader.getInstance(project).activate();
        }
        return HubitatStubs.scope(project);
    }
}
