package com.jpage4500.hubitat.docs;

import com.intellij.openapi.application.ApplicationManager;
import com.intellij.openapi.application.PathManager;
import com.intellij.openapi.components.Service;
import com.jpage4500.hubitat.HubClient;
import com.jpage4500.hubitat.settings.HubConfig;
import com.jpage4500.hubitat.settings.HubitatSettingsState;
import com.jpage4500.hubitat.utils.NetworkHelper;
import org.jetbrains.annotations.TestOnly;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.stream.Stream;

/**
 * The default hub's API docs (HubDocs): downloaded in the background, kept on disk so they work while the hub is
 * offline, and read by HubDocsDocumentationProvider.
 * <p>
 * Nothing here touches the network on the caller's thread: current() only reads memory/disk, refresh() runs on a
 * pooled thread. A hub older than platform 2.5.2 has no docs (404): Quick Documentation then shows the stubs'
 * own descriptions.
 */
@Service(Service.Level.APP)
public final class HubDocsService {
    private static final Logger log = LoggerFactory.getLogger(HubDocsService.class);

    private static final String INDEX_FILE = "index.json";
    /** don't ask a hub that failed (offline, too old) again for this long */
    private static final long RETRY_AFTER_MS = 60 * 60 * 1000L;

    /** docs for one hub: the index plus whichever pages are downloaded */
    public static final class Docs {
        public final HubConfig hub;
        public final HubDocs.Catalog catalog;
        /** page id -> (member id -> description HTML) */
        private final Map<String, Map<String, String>> pages = new ConcurrentHashMap<>();

        Docs(HubConfig hub, HubDocs.Catalog catalog) {
            this.hub = hub;
            this.catalog = catalog;
        }

        @TestOnly
        public static Docs forTest(HubConfig hub, HubDocs.Catalog catalog, Map<String, Map<String, String>> pages) {
            Docs docs = new Docs(hub, catalog);
            docs.pages.putAll(pages);
            return docs;
        }

        /** @return full description (HTML) of a member, or null if its page isn't downloaded */
        public String description(HubDocs.Member member) {
            Map<String, String> page = pages.get(member.pageId());
            return page != null && member.id() != null ? page.get(member.id()) : null;
        }
    }

    private volatile Docs docs;
    private final AtomicBoolean refreshing = new AtomicBoolean();
    /** hub address -> when it was last asked for docs (this IDE session) */
    private final Map<String, Long> lastAttempt = new ConcurrentHashMap<>();

    public static HubDocsService getInstance() {
        return ApplicationManager.getApplication().getService(HubDocsService.class);
    }

    /**
     * @return docs of the default hub from memory or the disk cache, or null (turned off, no hub, none downloaded)
     */
    public Docs current() {
        HubitatSettingsState state = HubitatSettingsState.getInstance();
        HubConfig hub = state != null && state.hubDocs ? state.defaultHub() : null;
        if (hub == null) return null;
        Docs current = docs;
        if (current != null && current.hub.address.equalsIgnoreCase(hub.address)) return current;
        // first use, or the default hub changed: whatever is on disk for it
        current = loadFromDisk(hub);
        docs = current;
        return current;
    }

    @TestOnly
    public void setForTest(Docs docs) {
        this.docs = docs;
    }

    /**
     * download the default hub's docs in the background, at most once per session per hub (unless force)
     */
    public void refresh(boolean force) {
        HubitatSettingsState state = HubitatSettingsState.getInstance();
        if (state == null || !state.hubDocs) return;
        HubConfig hub = state.defaultHub();
        if (hub == null) return;
        Long last = lastAttempt.get(hub.address);
        if (!force && last != null && System.currentTimeMillis() - last < RETRY_AFTER_MS) return;
        if (!refreshing.compareAndSet(false, true)) return;
        lastAttempt.put(hub.address, System.currentTimeMillis());
        ApplicationManager.getApplication().executeOnPooledThread(() -> {
            try {
                download(hub);
            } catch (Exception e) {
                log.warn("refresh: {}: {}", hub.address, e.getMessage());
            } finally {
                refreshing.set(false);
            }
        });
    }

    private void download(HubConfig hub) throws IOException {
        NetworkHelper session = HubClient.newSession(hub);
        if (hub.loginEnabled()) {
            String error = HubClient.login(session, hub);
            if (error != null) {
                log.warn("download: {}", error);
                return;
            }
        }
        NetworkHelper.HttpResponse response = session.getRequest(hub.baseUrl() + "/developer-docs/" + INDEX_FILE);
        if (response.status == 404) {
            log.info("download: {} has no API docs (hub platform 2.5.2+ needed)", hub.address);
            return;
        } else if (response.status != 200 || response.body == null) {
            log.warn("download: {}: HTTP {}", hub.address, response.status);
            return;
        }
        HubDocs.Catalog catalog = HubDocs.parseIndex(response.body);
        Path dir = cacheDir(hub);
        Docs cached = loadFromDisk(hub);
        boolean changed = cached == null || !catalog.contentRevision.equals(cached.catalog.contentRevision)
                || !catalog.firmwareVersion.equals(cached.catalog.firmwareVersion);
        if (changed) {
            deleteDir(dir);
            Files.createDirectories(dir);
            Files.writeString(dir.resolve(INDEX_FILE), response.body, StandardCharsets.UTF_8);
        }
        Docs result = changed ? new Docs(hub, catalog) : cached;
        docs = result;
        log.info("download: {}: firmware {}, {} pages", hub.address, catalog.firmwareVersion, catalog.pageIds().size());

        // pages: full descriptions; only the ones not on disk yet
        for (String pageId : catalog.pageIds()) {
            if (result.pages.containsKey(pageId)) continue;
            NetworkHelper.HttpResponse page = session.getRequest(hub.baseUrl() + "/developer-docs/" + pageId + ".json");
            if (page.status != 200 || page.body == null) continue;
            try {
                result.pages.put(pageId, HubDocs.parsePage(page.body));
                Files.writeString(dir.resolve(pageId + ".json"), page.body, StandardCharsets.UTF_8);
            } catch (IllegalArgumentException e) {
                log.warn("download: page {}: {}", pageId, e.getMessage());
            }
        }
    }

    private Docs loadFromDisk(HubConfig hub) {
        Path dir = cacheDir(hub);
        Path index = dir.resolve(INDEX_FILE);
        if (!Files.isRegularFile(index)) return null;
        try {
            Docs result = new Docs(hub, HubDocs.parseIndex(Files.readString(index, StandardCharsets.UTF_8)));
            for (String pageId : result.catalog.pageIds()) {
                Path page = dir.resolve(pageId + ".json");
                if (!Files.isRegularFile(page)) continue;
                try {
                    result.pages.put(pageId, HubDocs.parsePage(Files.readString(page, StandardCharsets.UTF_8)));
                } catch (IllegalArgumentException e) {
                    log.warn("loadFromDisk: page {}: {}", pageId, e.getMessage());
                }
            }
            return result;
        } catch (IOException | IllegalArgumentException e) {
            log.warn("loadFromDisk: {}: {}", hub.address, e.getMessage());
            return null;
        }
    }

    /** <IDE system dir>/hubitat-docs/<hub address> */
    private static Path cacheDir(HubConfig hub) {
        String name = hub.address.replaceAll("[^A-Za-z0-9._-]", "_");
        return Path.of(PathManager.getSystemPath(), "hubitat-docs", name);
    }

    private static void deleteDir(Path dir) throws IOException {
        if (!Files.isDirectory(dir)) return;
        try (Stream<Path> files = Files.list(dir)) {
            for (Path file : (Iterable<Path>) files::iterator) Files.deleteIfExists(file);
        }
    }
}
