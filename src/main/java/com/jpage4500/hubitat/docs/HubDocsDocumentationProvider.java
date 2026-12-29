package com.jpage4500.hubitat.docs;

import com.intellij.lang.documentation.AbstractDocumentationProvider;
import com.intellij.lang.documentation.DocumentationMarkup;
import com.intellij.openapi.util.text.StringUtil;
import com.intellij.openapi.vfs.VfsUtilCore;
import com.intellij.openapi.vfs.VirtualFile;
import com.intellij.psi.PsiClass;
import com.intellij.psi.PsiElement;
import com.intellij.psi.PsiField;
import com.intellij.psi.PsiFile;
import com.intellij.psi.PsiMember;
import com.intellij.psi.PsiMethod;
import com.jpage4500.hubitat.completion.HubitatFileKind;
import com.jpage4500.hubitat.completion.HubitatStubs;
import com.jpage4500.hubitat.utils.TextUtils;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Quick Documentation for the Hubitat API from the hub's own docs (HubDocsService), when they're downloaded:
 * every overload's signature and full description, and a link to the hub's API documentation page.
 * <p>
 * Registered for Java ahead of the Java provider: the elements are the bundled stubs (Java). Anything else, or
 * no hub docs, returns null and the stub's Javadoc is shown as before.
 */
public class HubDocsDocumentationProvider extends AbstractDocumentationProvider {
    /** href="#id" (within the docs page) or href="/path" (on the hub) */
    private static final Pattern RELATIVE_HREF = Pattern.compile("href=([\"'])([#/][^\"']*)\\1");

    @Override
    public @Nullable String generateDoc(PsiElement element, @Nullable PsiElement originalElement) {
        if (!(element instanceof PsiMethod) && !(element instanceof PsiField)) return null;
        PsiMember member = (PsiMember) element;
        PsiClass owner = member.getContainingClass();
        if (owner == null || owner.getQualifiedName() == null || !isStub(owner)) return null;
        HubDocsService.Docs docs = HubDocsService.getInstance().current();
        if (docs == null) return null;

        List<String> classes = hubClasses(owner.getQualifiedName(), originalElement);
        List<HubDocs.Member> members = docs.catalog.lookup(classes, member.getName(), element instanceof PsiField);
        if (members.isEmpty()) return null;
        return render(docs, members);
    }

    private static boolean isStub(PsiClass owner) {
        PsiFile file = owner.getContainingFile();
        VirtualFile vFile = file != null ? file.getVirtualFile() : null;
        VirtualFile root = HubitatStubs.getRoot(owner.getProject());
        return vFile != null && root != null && VfsUtilCore.isAncestor(root, vFile, false);
    }

    /**
     * the hub's class names for a stub class: the plugin's API classes stand for the script an app/driver runs as
     */
    private static List<String> hubClasses(String stubClass, @Nullable PsiElement originalElement) {
        if (stubClass.equals(HubitatStubs.DRIVER_API)) return HubDocs.DRIVER_CLASSES;
        if (stubClass.equals(HubitatStubs.APP_API)) return HubDocs.APP_CLASSES;
        if (stubClass.equals(HubitatStubs.COMMON_API)) {
            // the same method can be documented for both: prefer the kind of file it's used in
            PsiFile file = originalElement != null ? originalElement.getContainingFile() : null;
            boolean app = file != null && HubitatFileKind.of(file) == HubitatFileKind.APP;
            List<String> result = new ArrayList<>(app ? HubDocs.APP_CLASSES : HubDocs.DRIVER_CLASSES);
            result.addAll(app ? HubDocs.DRIVER_CLASSES : HubDocs.APP_CLASSES);
            return result;
        }
        return List.of(stubClass);
    }

    static String render(HubDocsService.Docs docs, List<HubDocs.Member> members) {
        String baseUrl = docs.hub.baseUrl();
        StringBuilder sb = new StringBuilder();
        sb.append(DocumentationMarkup.DEFINITION_START);
        Set<String> signatures = new LinkedHashSet<>();
        for (HubDocs.Member member : members) {
            signatures.add(TextUtils.notEmpty(member.signature()) ? member.signature()
                    : TextUtils.notNull(member.type()) + " " + member.name());
        }
        sb.append(StringUtil.escapeXmlEntities(String.join("\n", signatures)));
        sb.append(DocumentationMarkup.DEFINITION_END);

        sb.append(DocumentationMarkup.CONTENT_START);
        Set<String> descriptions = new LinkedHashSet<>();
        for (HubDocs.Member member : members) {
            String html = docs.description(member);
            if (TextUtils.notEmpty(html)) {
                descriptions.add((members.size() > 1 ? "<p><code>" + StringUtil.escapeXmlEntities(
                        TextUtils.notNull(member.signature())) + "</code></p>" : "") + absoluteLinks(html, baseUrl));
            } else if (TextUtils.notEmpty(member.summary())) {
                descriptions.add("<p>" + StringUtil.escapeXmlEntities(member.summary()) + "</p>");
            }
        }
        sb.append(String.join("", descriptions));
        sb.append(DocumentationMarkup.CONTENT_END);

        HubDocs.Member first = members.get(0);
        String link = baseUrl + "/hub/developerDocumentation" + (first.id() != null ? "#" + first.id() : "");
        sb.append(DocumentationMarkup.SECTIONS_START);
        sb.append(DocumentationMarkup.SECTION_HEADER_START).append("Source:").append(DocumentationMarkup.SECTION_SEPARATOR);
        sb.append("<a href=\"").append(StringUtil.escapeXmlEntities(link)).append("\">Hub API documentation</a>")
                .append(" (platform ").append(StringUtil.escapeXmlEntities(docs.catalog.firmwareVersion)).append(")");
        sb.append(DocumentationMarkup.SECTION_END);
        sb.append(DocumentationMarkup.SECTIONS_END);
        return sb.toString();
    }

    /** the docs are written for the hub's own page: make its links work from the IDE */
    static String absoluteLinks(String html, String baseUrl) {
        Matcher matcher = RELATIVE_HREF.matcher(html);
        StringBuilder sb = new StringBuilder();
        while (matcher.find()) {
            String target = matcher.group(2);
            String url = target.startsWith("#") ? baseUrl + "/hub/developerDocumentation" + target : baseUrl + target;
            matcher.appendReplacement(sb, Matcher.quoteReplacement("href=\"" + url + "\""));
        }
        matcher.appendTail(sb);
        return sb.toString();
    }
}
