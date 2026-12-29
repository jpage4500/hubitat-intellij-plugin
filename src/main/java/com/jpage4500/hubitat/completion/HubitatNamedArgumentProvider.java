package com.jpage4500.hubitat.completion;

import com.intellij.psi.PsiClass;
import com.intellij.psi.PsiClassType;
import com.intellij.psi.PsiElement;
import com.intellij.psi.PsiField;
import com.intellij.psi.PsiMethod;
import com.intellij.psi.PsiModifier;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.plugins.groovy.extensions.GroovyNamedArgumentProvider;
import org.jetbrains.plugins.groovy.extensions.NamedArgumentDescriptor;
import org.jetbrains.plugins.groovy.lang.psi.api.GroovyResolveResult;
import org.jetbrains.plugins.groovy.lang.psi.api.statements.expressions.GrCall;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Completes the named arguments of Hubitat calls that take an options map:
 * {@code input name: "x", type: "bool", <caret>} offers title, defaultValue, required..
 * <p>
 * Also Z-Wave commands: {@code zwave.basicV1.basicSet(<caret>)} offers the command's fields (value)
 */
public class HubitatNamedArgumentProvider extends GroovyNamedArgumentProvider {
    /**
     * "Class.method" (simple class name of the stub API class) -> keys
     * NOTE: all untyped - a typed key (eg: TYPE_BOOL) gets its value type-checked, and values like
     * required: settings.x are fine at runtime
     */
    private static final Map<String, List<String>> ARGUMENTS = new HashMap<>();

    static {
        List<String> http = List.of("uri", "path", "query", "headers", "contentType", "requestContentType", "body",
                "timeout", "textParser", "ignoreSSLIssues");
        List<String> input = List.of("name", "type", "title", "description", "defaultValue", "required", "multiple",
                "options", "range", "submitOnChange", "width", "newLineAfter", "hideWhenEmpty", "displayDuringSetup",
                "showFilter");
        args("CommonApi.input", input);
        for (String method : List.of("httpGet", "httpPost", "httpPut", "httpDelete")) args("CommonApi." + method, http);
        args("CommonApi.sendLocationEvent", List.of("name", "value", "descriptionText", "isStateChange", "data"));

        args("DriverApi.sendEvent", List.of("name", "value", "unit", "descriptionText", "isStateChange", "type", "data"));
        args("DriverApi.definition", List.of("name", "namespace", "author", "importUrl", "singleThreaded"));
        args("DriverApi.fingerprint", List.of("profileId", "endpointId", "inClusters", "outClusters", "manufacturer",
                "model", "deviceJoinName", "mfr", "prod", "deviceId", "controllerType"));

        args("AppApi.definition", List.of("name", "namespace", "author", "description", "category", "iconUrl",
                "iconX2Url", "iconX3Url", "singleInstance", "installOnOpen", "parent", "oauth", "importUrl",
                "documentationLink", "singleThreaded"));
        List<String> page = List.of("name", "title", "install", "uninstall", "nextPage", "refreshInterval");
        args("AppApi.page", page);
        args("AppApi.dynamicPage", page);
        args("AppApi.href", List.of("name", "title", "description", "page", "url", "style", "params", "required", "state"));
        args("AppApi.label", List.of("title", "description", "required"));
        args("AppApi.mode", List.of("title", "description", "required", "multiple"));
    }

    private static void args(String method, List<String> keys) {
        ARGUMENTS.put(method, keys);
    }

    @Override
    public void getNamedArguments(@NotNull GrCall call, @NotNull GroovyResolveResult resolveResult,
                                  @Nullable String argumentName, boolean forCompletion,
                                  @NotNull Map<String, NamedArgumentDescriptor> result) {
        List<String> keys = keysFor(resolveResult.getElement());
        if (keys == null) return;
        for (String key : keys) {
            if (argumentName != null && !argumentName.equals(key)) continue;
            result.put(key, NamedArgumentDescriptor.SIMPLE_ON_TOP);
        }
    }

    /** @return the named arguments of a Hubitat API method (one of the stub API classes), or null */
    private static List<String> keysFor(@Nullable PsiElement element) {
        if (!(element instanceof PsiMethod method)) return null;
        PsiClass owner = method.getContainingClass();
        if (owner == null) return null;
        String qualifiedName = owner.getQualifiedName();
        if (qualifiedName != null && qualifiedName.startsWith(HubitatStubs.ZWAVE_FACTORY_PACKAGE + ".")) {
            return zwaveKeys(method);
        }
        if (!HubitatStubs.COMMON_API.equals(qualifiedName) && !HubitatStubs.DRIVER_API.equals(qualifiedName)
                && !HubitatStubs.APP_API.equals(qualifiedName)) {
            return null;
        }
        return ARGUMENTS.get(owner.getName() + "." + method.getName());
    }

    /** zwave.basicV1.basicSet(value: 0xFF): the fields of the command it makes */
    private static List<String> zwaveKeys(PsiMethod method) {
        if (!(method.getReturnType() instanceof PsiClassType type)) return null;
        PsiClass command = type.resolve();
        if (command == null) return null;
        List<String> keys = new ArrayList<>();
        // own fields only: commandClassId and commandId (from Command) aren't set this way
        for (PsiField field : command.getFields()) {
            if (!field.hasModifierProperty(PsiModifier.STATIC)) keys.add(field.getName());
        }
        return keys;
    }
}
