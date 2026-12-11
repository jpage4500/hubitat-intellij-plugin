package com.jpage4500.hubitat.docs;

import com.intellij.openapi.fileEditor.FileEditorManager;
import com.intellij.openapi.fileEditor.FileEditorManagerListener;
import com.intellij.openapi.vfs.VirtualFile;
import org.jetbrains.annotations.NotNull;

/**
 * Opening a Groovy file starts a background download of the hub's API docs, so they're ready by the time Quick
 * Documentation is used. At most once an hour per hub (see HubDocsService.refresh).
 */
public class HubDocsPreloader implements FileEditorManagerListener {
    @Override
    public void fileOpened(@NotNull FileEditorManager source, @NotNull VirtualFile file) {
        if ("groovy".equalsIgnoreCase(file.getExtension())) HubDocsService.getInstance().refresh(false);
    }
}
