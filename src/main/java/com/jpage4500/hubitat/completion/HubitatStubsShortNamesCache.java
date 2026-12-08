package com.jpage4500.hubitat.completion;

import com.intellij.openapi.project.Project;
import com.intellij.psi.JavaPsiFacade;
import com.intellij.psi.PsiClass;
import com.intellij.psi.PsiField;
import com.intellij.psi.PsiMethod;
import com.intellij.psi.search.GlobalSearchScope;
import com.intellij.psi.search.PsiShortNamesCache;
import com.intellij.util.ArrayUtil;
import com.intellij.util.Processor;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

/**
 * Lists the stub classes by short name, which is what class-name completion and the "Import class" quick fix
 * search: typing HubAct offers hubitat.device.HubAction and adds the import. Same reason as
 * HubitatStubsElementFinder: IntelliJ's own index never sees the stubs. Only answers for scopes that include the
 * stubs, ie: Hubitat files.
 */
public class HubitatStubsShortNamesCache extends PsiShortNamesCache {
    private final Project project;

    public HubitatStubsShortNamesCache(Project project) {
        this.project = project;
    }

    @Override
    public PsiClass @NotNull [] getClassesByName(@NotNull String name, @NotNull GlobalSearchScope scope) {
        List<PsiClass> result = new ArrayList<>();
        JavaPsiFacade facade = JavaPsiFacade.getInstance(project);
        for (String qualifiedName : HubitatStubs.importableClasses()) {
            if (!qualifiedName.equals(name) && !qualifiedName.endsWith("." + name)) continue;
            // through HubitatStubsElementFinder, which checks the scope
            PsiClass psiClass = facade.findClass(qualifiedName, scope);
            if (psiClass != null) result.add(psiClass);
        }
        return result.toArray(PsiClass.EMPTY_ARRAY);
    }

    @Override
    public String @NotNull [] getAllClassNames() {
        return HubitatStubs.importableClasses().stream()
                .map(qualifiedName -> qualifiedName.substring(qualifiedName.lastIndexOf('.') + 1))
                .distinct()
                .toArray(String[]::new);
    }

    // classes only: methods and fields are reached through their class

    @Override
    public PsiMethod @NotNull [] getMethodsByName(@NotNull String name, @NotNull GlobalSearchScope scope) {
        return PsiMethod.EMPTY_ARRAY;
    }

    @Override
    public PsiMethod @NotNull [] getMethodsByNameIfNotMoreThan(@NotNull String name, @NotNull GlobalSearchScope scope,
                                                               int maxCount) {
        return PsiMethod.EMPTY_ARRAY;
    }

    @Override
    public PsiField @NotNull [] getFieldsByNameIfNotMoreThan(@NotNull String name, @NotNull GlobalSearchScope scope,
                                                             int maxCount) {
        return PsiField.EMPTY_ARRAY;
    }

    @Override
    public boolean processMethodsWithName(@NotNull String name, @NotNull GlobalSearchScope scope,
                                          @NotNull Processor<? super PsiMethod> processor) {
        return true;
    }

    @Override
    public String @NotNull [] getAllMethodNames() {
        return ArrayUtil.EMPTY_STRING_ARRAY;
    }

    @Override
    public PsiField @NotNull [] getFieldsByName(@NotNull String name, @NotNull GlobalSearchScope scope) {
        return PsiField.EMPTY_ARRAY;
    }

    @Override
    public String @NotNull [] getAllFieldNames() {
        return ArrayUtil.EMPTY_STRING_ARRAY;
    }
}
