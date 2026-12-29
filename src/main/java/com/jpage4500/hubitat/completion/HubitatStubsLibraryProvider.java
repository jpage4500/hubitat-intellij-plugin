package com.jpage4500.hubitat.completion;

import com.intellij.navigation.ItemPresentation;
import com.intellij.openapi.project.Project;
import com.intellij.openapi.roots.AdditionalLibraryRootsProvider;
import com.intellij.openapi.roots.SyntheticLibrary;
import com.intellij.openapi.vfs.VirtualFile;
import org.jetbrains.annotations.NotNull;

import javax.swing.Icon;
import java.util.Collection;
import java.util.List;
import java.util.Objects;

/**
 * Makes IntelliJ index the bundled stubs without adding a library to the user's project. Shows up under
 * "External Libraries" as "Hubitat API (stubs)". Only in projects where a Hubitat file was opened (HubitatStubsLoader).
 */
public class HubitatStubsLibraryProvider extends AdditionalLibraryRootsProvider {
    @Override
    public @NotNull Collection<SyntheticLibrary> getAdditionalProjectLibraries(@NotNull Project project) {
        VirtualFile root = HubitatStubs.getRoot(project);
        if (root == null) return List.of();
        return List.of(new StubsLibrary(root));
    }

    private static class StubsLibrary extends SyntheticLibrary implements ItemPresentation {
        private final VirtualFile root;

        StubsLibrary(VirtualFile root) {
            super(HubitatStubs.LIBRARY_ID, null);
            this.root = root;
        }

        @Override
        public @NotNull Collection<VirtualFile> getSourceRoots() {
            return List.of(root);
        }

        @Override
        public String getPresentableText() {
            return HubitatStubs.LIBRARY_NAME;
        }

        @Override
        public Icon getIcon(boolean unused) {
            return null;
        }

        @Override
        public boolean equals(Object o) {
            return o instanceof StubsLibrary && Objects.equals(root, ((StubsLibrary) o).root);
        }

        @Override
        public int hashCode() {
            return root.hashCode();
        }
    }
}
