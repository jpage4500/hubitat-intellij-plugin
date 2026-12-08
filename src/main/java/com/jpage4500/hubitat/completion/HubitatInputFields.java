package com.jpage4500.hubitat.completion;

import com.intellij.psi.JavaPsiFacade;
import com.intellij.psi.PsiElement;
import com.intellij.psi.PsiElementFactory;
import com.intellij.psi.PsiField;
import com.intellij.psi.PsiFile;
import com.intellij.psi.PsiType;
import com.intellij.psi.impl.light.LightFieldBuilder;
import com.intellij.psi.util.CachedValueProvider;
import com.intellij.psi.util.CachedValuesManager;
import com.intellij.util.IncorrectOperationException;
import com.jpage4500.hubitat.HubitatInputs;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * A variable for each input(..) in a Hubitat file (see HubitatInputs): {@code if (debugLog)} resolves, is typed
 * from the input's type, and Cmd+click goes to the input line. Cached per file until its text changes.
 */
public final class HubitatInputFields {
    private HubitatInputFields() {
    }

    /** name -> field; empty when the file isn't a Hubitat file */
    public static Map<String, PsiField> of(PsiFile file) {
        if (HubitatFileKind.of(file) == HubitatFileKind.NONE) return Map.of();
        PsiFile original = file.getOriginalFile();
        return CachedValuesManager.getCachedValue(original,
                () -> CachedValueProvider.Result.create(create(original), original));
    }

    private static Map<String, PsiField> create(PsiFile file) {
        PsiElementFactory factory = JavaPsiFacade.getElementFactory(file.getProject());
        Map<String, PsiField> fields = new LinkedHashMap<>();
        for (HubitatInputs.Input input : HubitatInputs.parse(file.getText())) {
            PsiElement nameElement = file.findElementAt(input.nameOffset());
            if (nameElement == null) continue;
            PsiType type;
            try {
                // the file as context: resolves stub types (DeviceWrapper) through its enlarged resolve scope
                type = factory.createTypeFromText(input.javaType(), file);
            } catch (IncorrectOperationException e) {
                type = PsiType.getJavaLangObject(file.getManager(), file.getResolveScope());
            }
            fields.put(input.name(), new LightFieldBuilder(input.name(), type, nameElement));
        }
        return Collections.unmodifiableMap(fields);
    }
}
