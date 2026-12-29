package com.jpage4500.hubitat.docs;

import com.intellij.openapi.application.ReadAction;
import com.intellij.openapi.fileEditor.FileEditorManager;
import com.intellij.openapi.fileEditor.FileEditorManagerListener;
import com.intellij.openapi.project.Project;
import com.intellij.openapi.vfs.VirtualFile;
import com.intellij.psi.PsiFile;
import com.intellij.psi.PsiManager;
import com.intellij.util.concurrency.AppExecutorUtil;
import com.jpage4500.hubitat.completion.HubitatFileKind;
import com.jpage4500.hubitat.completion.HubitatStubsLoader;
import org.jetbrains.annotations.NotNull;

/**
 * Opening a Hubitat app or driver loads the API stubs for the project, and starts a background download of the hub's
 * API docs, so they're ready by the time Quick Documentation is used (at most once an hour per hub, see
 * HubDocsService.refresh). Any other file, Groovy or not, does nothing.
 */
public class HubDocsPreloader implements FileEditorManagerListener {
    @Override
    public void fileOpened(@NotNull FileEditorManager source, @NotNull VirtualFile file) {
        if (!"groovy".equalsIgnoreCase(file.getExtension())) return;
        Project project = source.getProject();
        // reads and parses the file: not on the EDT
        ReadAction.nonBlocking(() -> isHubitat(project, file))
                .expireWhen(() -> project.isDisposed() || !file.isValid())
                .submit(AppExecutorUtil.getAppExecutorService())
                .onSuccess(hubitat -> {
                    if (!hubitat || project.isDisposed()) return;
                    HubitatStubsLoader.getInstance(project).activate();
                    HubDocsService.getInstance().refresh(false);
                });
    }

    private static boolean isHubitat(Project project, VirtualFile file) {
        PsiFile psiFile = PsiManager.getInstance(project).findFile(file);
        return psiFile != null && HubitatFileKind.of(psiFile) != HubitatFileKind.NONE;
    }
}
