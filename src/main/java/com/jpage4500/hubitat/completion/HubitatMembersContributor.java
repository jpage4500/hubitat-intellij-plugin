package com.jpage4500.hubitat.completion;

import com.intellij.psi.JavaPsiFacade;
import com.intellij.psi.PsiClass;
import com.intellij.psi.PsiElement;
import com.intellij.psi.PsiField;
import com.intellij.psi.PsiMethod;
import com.intellij.psi.PsiType;
import com.intellij.psi.ResolveState;
import com.intellij.psi.scope.ElementClassHint;
import com.intellij.psi.scope.PsiScopeProcessor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.plugins.groovy.lang.psi.impl.synthetic.GroovyScriptClass;
import org.jetbrains.plugins.groovy.lang.resolve.NonCodeMembersContributor;
import org.jetbrains.plugins.groovy.lang.resolve.ResolveUtil;

import java.util.Map;

/**
 * Adds Hubitat's built-ins (log, settings, state, sendEvent(), input(), runIn()...) and the file's own input names
 * (see HubitatInputFields) to an app or driver as if the script declared them. This is what a GDSL file would do,
 * without running a script in the IDE.
 * <p>
 * The members are the fields and methods of the stub API classes (HubitatFileKind.apiClasses); only their own
 * declarations are offered, not what they inherit from Object, which the script already has.
 */
public class HubitatMembersContributor extends NonCodeMembersContributor {
    @Override
    public void processDynamicElements(@NotNull PsiType qualifierType,
                                       @Nullable PsiClass aClass,
                                       @NotNull PsiScopeProcessor processor,
                                       @NotNull PsiElement place,
                                       @NotNull ResolveState state) {
        // only unqualified references in the script itself (and closures in it, which fall back to the script)
        if (!(aClass instanceof GroovyScriptClass)) return;
        HubitatFileKind kind = HubitatFileKind.of(aClass.getContainingFile());
        if (kind == HubitatFileKind.NONE) return;

        // name is null during completion (wants everything), set when resolving one reference
        String name = ResolveUtil.getNameHint(processor);
        ElementClassHint classHint = processor.getHint(ElementClassHint.KEY);
        boolean methods = ResolveUtil.shouldProcessMethods(classHint);
        boolean properties = ResolveUtil.shouldProcessProperties(classHint);

        JavaPsiFacade facade = JavaPsiFacade.getInstance(place.getProject());
        for (String className : kind.apiClasses) {
            PsiClass api = facade.findClass(className, HubitatStubs.scope(place.getProject()));
            if (api == null) continue;
            if (methods) {
                PsiMethod[] list = name == null ? api.getMethods() : api.findMethodsByName(name, false);
                for (PsiMethod method : list) {
                    if (method.isConstructor()) continue;
                    if (!processor.execute(method, state)) return;
                }
            }
            if (properties) {
                if (name == null) {
                    for (PsiField field : api.getFields()) {
                        if (!processor.execute(field, state)) return;
                    }
                } else {
                    PsiField field = api.findFieldByName(name, false);
                    if (field != null && !processor.execute(field, state)) return;
                }
            }
        }

        // the file's own inputs: input name: "debugLog" -> if (debugLog)
        if (properties) {
            Map<String, PsiField> inputs = HubitatInputFields.of(aClass.getContainingFile());
            if (name == null) {
                for (PsiField field : inputs.values()) {
                    if (!processor.execute(field, state)) return;
                }
            } else {
                PsiField field = inputs.get(name);
                if (field != null && !processor.execute(field, state)) return;
            }
        }
    }
}
