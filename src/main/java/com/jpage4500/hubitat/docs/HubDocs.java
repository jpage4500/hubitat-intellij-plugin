package com.jpage4500.hubitat.docs;

import com.google.gson.Gson;
import com.google.gson.JsonParseException;
import com.jpage4500.hubitat.utils.TextUtils;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * The hub's own API documentation (hub platform 2.5.2+), as served by the hub:
 * <ul>
 * <li>GET /developer-docs/index.json - every page (a class or capability) and its members, with a one-line summary</li>
 * <li>GET /developer-docs/{pageId}.json - a page's full descriptions (HTML)</li>
 * </ul>
 * Pure parsing and lookup, no IntelliJ classes, so it can be unit tested (see HubDocsTest).
 */
public final class HubDocs {
    /** the index.json format this understands */
    public static final int SCHEMA_VERSION = 1;

    /** the classes an app's script runs as: their members are what an app can call without a qualifier */
    public static final List<String> APP_CLASSES = List.of(
            "com.hubitat.hub.executor.AppDelegatingScript", "com.hubitat.hub.executor.AppExecutor");
    /** same for a driver */
    public static final List<String> DRIVER_CLASSES = List.of(
            "com.hubitat.hub.executor.DeviceDelegatingScript", "com.hubitat.hub.executor.DeviceExecutor");

    /** page ids become file names (cache) and URL paths: nothing else allowed */
    private static final String PAGE_ID_PATTERN = "[A-Za-z0-9._-]+";

    /** NOTE: not GsonHelper's - that one renames fields to snake_case, the hub's JSON is camelCase */
    private static final Gson GSON = new Gson();

    private HubDocs() {
    }

    // ---- JSON as the hub serves it ----

    private static class RawIndex {
        Integer schemaVersion;
        String firmwareVersion;
        String contentRevision;
        List<RawPage> pages;
    }

    private static class RawPage {
        String id;
        String kind;
        String className;
        String label;
        List<String> extendsPageIds;
        List<RawMember> methods;
        List<RawMember> properties;
    }

    private static class RawMember {
        String id;
        String kind;
        String name;
        String signature;
        String type;
        String summary;
        String descriptionHtml;
    }

    private static class RawPageFile {
        String id;
        List<RawMember> methods;
        List<RawMember> properties;
    }

    // ---- parsed ----

    /**
     * @param kind      method, property, constructor, enumConstant
     * @param signature eg: "void runIn(Long delayInSeconds, String handlerMethod, Map options = null)"
     * @param summary   one line, plain text
     */
    public record Member(String id, String pageId, String kind, String name, String signature, String type,
                         String summary) {
        public boolean isProperty() {
            return "property".equals(kind);
        }
    }

    public record Page(String id, String className, String label, List<String> extendsPageIds, List<Member> members) {
    }

    public static final class Catalog {
        public final String firmwareVersion;
        public final String contentRevision;
        private final Map<String, Page> pagesById = new LinkedHashMap<>();
        private final Map<String, List<Page>> pagesByClass = new HashMap<>();

        Catalog(String firmwareVersion, String contentRevision, List<Page> pages) {
            this.firmwareVersion = firmwareVersion;
            this.contentRevision = contentRevision;
            for (Page page : pages) {
                pagesById.put(page.id(), page);
                if (page.className() != null) {
                    pagesByClass.computeIfAbsent(page.className(), k -> new ArrayList<>()).add(page);
                }
            }
        }

        public List<String> pageIds() {
            return new ArrayList<>(pagesById.keySet());
        }

        public Page page(String id) {
            return pagesById.get(id);
        }

        /**
         * members named name, on the first class (in order) that has any, including what its pages extend
         *
         * @param classNames Java class names, eg: com.hubitat.app.DeviceWrapper
         * @param property   true = a field (log, device): also matches a getter (getLog)
         * @return every overload, or an empty list
         */
        public List<Member> lookup(List<String> classNames, String name, boolean property) {
            for (String className : classNames) {
                List<Member> result = lookup(className, name);
                if (result.isEmpty() && property && TextUtils.notEmpty(name)) {
                    result = lookup(className, "get" + Character.toUpperCase(name.charAt(0)) + name.substring(1));
                }
                if (!result.isEmpty()) return result;
            }
            return List.of();
        }

        private List<Member> lookup(String className, String name) {
            List<Member> result = new ArrayList<>();
            Set<String> visited = new HashSet<>();
            Deque<Page> queue = new ArrayDeque<>(pagesByClass.getOrDefault(className, List.of()));
            while (!queue.isEmpty()) {
                Page page = queue.poll();
                if (!visited.add(page.id())) continue;
                for (Member member : page.members()) {
                    if (name.equals(member.name())) result.add(member);
                }
                // inherited members, unless this page has its own (an override documents itself)
                if (result.isEmpty()) {
                    for (String id : page.extendsPageIds()) {
                        Page parent = pagesById.get(id);
                        if (parent != null) queue.add(parent);
                    }
                }
            }
            return result;
        }
    }

    /**
     * @return parsed index.json
     * @throws IllegalArgumentException not valid JSON, or a format this doesn't understand
     */
    public static Catalog parseIndex(String json) {
        RawIndex raw = read(json, RawIndex.class);
        if (raw.schemaVersion == null || raw.schemaVersion != SCHEMA_VERSION) {
            throw new IllegalArgumentException("unsupported docs schema version: " + raw.schemaVersion);
        }
        List<Page> pages = new ArrayList<>();
        if (raw.pages != null) {
            for (RawPage rawPage : raw.pages) {
                if (rawPage == null || !isValidPageId(rawPage.id)) continue;
                List<Member> members = new ArrayList<>();
                addMembers(members, rawPage.id, rawPage.methods);
                addMembers(members, rawPage.id, rawPage.properties);
                pages.add(new Page(rawPage.id, rawPage.className, rawPage.label,
                        rawPage.extendsPageIds != null ? rawPage.extendsPageIds : List.of(),
                        Collections.unmodifiableList(members)));
            }
        }
        return new Catalog(TextUtils.notNull(raw.firmwareVersion), TextUtils.notNull(raw.contentRevision), pages);
    }

    private static void addMembers(List<Member> members, String pageId, List<RawMember> rawMembers) {
        if (rawMembers == null) return;
        for (RawMember raw : rawMembers) {
            if (raw == null || TextUtils.isEmpty(raw.name)) continue;
            members.add(new Member(raw.id, pageId, raw.kind, raw.name, raw.signature, raw.type, raw.summary));
        }
    }

    /**
     * @return a page file's full descriptions: member id -> HTML
     * @throws IllegalArgumentException not valid JSON
     */
    public static Map<String, String> parsePage(String json) {
        RawPageFile raw = read(json, RawPageFile.class);
        Map<String, String> result = new HashMap<>();
        for (List<RawMember> list : List.of(raw.methods != null ? raw.methods : List.<RawMember>of(),
                raw.properties != null ? raw.properties : List.<RawMember>of())) {
            for (RawMember member : list) {
                if (member != null && member.id != null && TextUtils.notEmpty(member.descriptionHtml)) {
                    result.put(member.id, member.descriptionHtml.trim());
                }
            }
        }
        return result;
    }

    public static boolean isValidPageId(String id) {
        return id != null && id.matches(PAGE_ID_PATTERN) && !id.startsWith(".");
    }

    private static <T> T read(String json, Class<T> type) {
        if (TextUtils.isEmpty(json)) throw new IllegalArgumentException("empty docs file");
        try {
            T result = GSON.fromJson(json, type);
            if (result == null) throw new IllegalArgumentException("empty docs file");
            return result;
        } catch (JsonParseException e) {
            throw new IllegalArgumentException("docs file is not valid JSON: " + e.getMessage(), e);
        }
    }
}
