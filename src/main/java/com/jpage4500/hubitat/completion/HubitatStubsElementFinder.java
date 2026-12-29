package com.jpage4500.hubitat.completion;

import com.intellij.openapi.project.Project;
import com.intellij.openapi.vfs.VirtualFile;
import com.intellij.psi.PsiClass;
import com.intellij.psi.PsiElementFinder;
import com.intellij.psi.PsiFile;
import com.intellij.psi.PsiJavaFile;
import com.intellij.psi.PsiManager;
import com.intellij.psi.PsiPackage;
import com.intellij.psi.impl.file.PsiPackageImpl;
import com.intellij.psi.search.GlobalSearchScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

/**
 * Finds stub classes and packages by name: "hubitat.device.HubAction" -> hubitat/device/HubAction.java under the
 * stubs root.
 * <p>
 * Needed because IntelliJ only indexes .java files that are in a project source root, so source stubs in a
 * bundled library are never in the class index. Only answers for scopes that include the stubs, which
 * HubitatResolveScopeEnlarger adds for Hubitat files only.
 */
public class HubitatStubsElementFinder extends PsiElementFinder {
    private final Project project;

    public HubitatStubsElementFinder(Project project) {
        this.project = project;
    }

    @Override
    public @Nullable PsiClass findClass(@NotNull String qualifiedName, @NotNull GlobalSearchScope scope) {
        if (!HubitatStubs.mayContain(qualifiedName)) return null;
        VirtualFile root = HubitatStubs.getRoot(project);
        if (root == null) return null;
        // top-level classes only; the stubs have no nested classes
        VirtualFile file = root.findFileByRelativePath(qualifiedName.replace('.', '/') + ".java");
        if (file == null || !scope.contains(file)) return null;
        PsiFile psiFile = PsiManager.getInstance(project).findFile(file);
        if (!(psiFile instanceof PsiJavaFile)) return null;
        for (PsiClass psiClass : ((PsiJavaFile) psiFile).getClasses()) {
            if (qualifiedName.equals(psiClass.getQualifiedName())) return psiClass;
        }
        return null;
    }

    @Override
    public PsiClass @NotNull [] findClasses(@NotNull String qualifiedName, @NotNull GlobalSearchScope scope) {
        PsiClass psiClass = findClass(qualifiedName, scope);
        return psiClass != null ? new PsiClass[]{psiClass} : PsiClass.EMPTY_ARRAY;
    }

    /** so the "hubitat.device" part of an import resolves too */
    @Override
    public @Nullable PsiPackage findPackage(@NotNull String qualifiedName) {
        VirtualFile dir = packageDir(project, qualifiedName);
        return dir != null ? new StubPackage(PsiManager.getInstance(project), qualifiedName) : null;
    }

    @Override
    public PsiClass @NotNull [] getClasses(@NotNull PsiPackage psiPackage, @NotNull GlobalSearchScope scope) {
        VirtualFile dir = packageDir(project, psiPackage.getQualifiedName());
        if (dir == null) return PsiClass.EMPTY_ARRAY;
        List<PsiClass> result = new ArrayList<>();
        for (VirtualFile child : dir.getChildren()) {
            if (child.isDirectory() || !"java".equals(child.getExtension()) || !scope.contains(child)) continue;
            PsiFile psiFile = PsiManager.getInstance(project).findFile(child);
            if (psiFile instanceof PsiJavaFile) {
                for (PsiClass psiClass : ((PsiJavaFile) psiFile).getClasses()) result.add(psiClass);
            }
        }
        return result.toArray(PsiClass.EMPTY_ARRAY);
    }

    @Override
    public PsiPackage @NotNull [] getSubPackages(@NotNull PsiPackage psiPackage, @NotNull GlobalSearchScope scope) {
        String name = psiPackage.getQualifiedName();
        VirtualFile dir = packageDir(project, name);
        if (dir == null) return PsiPackage.EMPTY_ARRAY;
        List<PsiPackage> result = new ArrayList<>();
        for (VirtualFile child : dir.getChildren()) {
            if (!child.isDirectory() || !scope.contains(child)) continue;
            String childName = name.isEmpty() ? child.getName() : name + "." + child.getName();
            result.add(new StubPackage(PsiManager.getInstance(project), childName));
        }
        return result.toArray(PsiPackage.EMPTY_ARRAY);
    }

    /**
     * PsiPackageImpl is only valid when IntelliJ's package index has a folder for it, which it never does for the
     * stubs (see class comment) - and an invalid package fails when an import is added
     */
    private static class StubPackage extends PsiPackageImpl {
        StubPackage(PsiManager manager, String qualifiedName) {
            super(manager, qualifiedName);
        }

        @Override
        public boolean isValid() {
            return !getProject().isDisposed() && packageDir(getProject(), getQualifiedName()) != null;
        }
    }

    private static VirtualFile packageDir(Project project, String qualifiedName) {
        if (qualifiedName.isEmpty() || !HubitatStubs.mayContain(qualifiedName)) return null;
        VirtualFile root = HubitatStubs.getRoot(project);
        if (root == null) return null;
        VirtualFile dir = root.findFileByRelativePath(qualifiedName.replace('.', '/'));
        return dir != null && dir.isDirectory() ? dir : null;
    }
}
