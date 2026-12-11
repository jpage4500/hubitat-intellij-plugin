package com.jpage4500.hubitat.completion;

import com.intellij.codeInsight.daemon.ImplicitUsageProvider;
import com.intellij.psi.PsiElement;
import com.intellij.psi.PsiFile;
import com.intellij.psi.PsiMethod;
import com.intellij.psi.util.CachedValueProvider;
import com.intellij.psi.util.CachedValuesManager;
import com.jpage4500.hubitat.HubitatCallbacks;
import org.jetbrains.annotations.NotNull;

import java.util.Set;

/**
 * Methods the hub calls by name (installed(), parse(), a capability's commands, handlers named in a string like
 * runIn(60, "refresh")) aren't reported as unused. See HubitatCallbacks.
 */
public class HubitatImplicitUsageProvider implements ImplicitUsageProvider {
    @Override
    public boolean isImplicitUsage(@NotNull PsiElement element) {
        if (!(element instanceof PsiMethod method) || method.isConstructor()) return false;
        PsiFile file = element.getContainingFile();
        if (file == null) return false;
        if (HubitatFileKind.of(file) == HubitatFileKind.NONE) return false;
        return methodNames(file.getOriginalFile()).contains(method.getName());
    }

    /**
     * NOTE: app and driver callbacks both count, whatever the file is: the file's type can change without its text
     * changing (picked in the install dialog), and an app's unused parse() isn't worth a stale cache
     */
    private static Set<String> methodNames(PsiFile file) {
        return CachedValuesManager.getCachedValue(file, () ->
                CachedValueProvider.Result.create(HubitatCallbacks.methodNames(file.getText(), null), file));
    }

    @Override
    public boolean isImplicitRead(@NotNull PsiElement element) {
        return false;
    }

    @Override
    public boolean isImplicitWrite(@NotNull PsiElement element) {
        return false;
    }
}
