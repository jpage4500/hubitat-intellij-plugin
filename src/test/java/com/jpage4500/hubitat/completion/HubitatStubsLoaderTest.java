package com.jpage4500.hubitat.completion;

import com.intellij.codeInsight.completion.CompletionType;
import com.intellij.openapi.project.Project;
import com.intellij.openapi.roots.AdditionalLibraryRootsProvider;
import com.intellij.openapi.vfs.VfsUtilCore;
import com.intellij.openapi.vfs.VirtualFile;
import com.intellij.psi.JavaPsiFacade;
import com.intellij.psi.PsiDocumentManager;
import com.intellij.psi.search.GlobalSearchScope;
import com.intellij.testFramework.PlatformTestUtil;
import com.intellij.testFramework.fixtures.BasePlatformTestCase;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Stream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/**
 * The stubs are only loaded in a project once a Hubitat file is opened in it, and their archive is unpacked once
 */
public class HubitatStubsLoaderTest extends BasePlatformTestCase {
    private static final String DRIVER = """
            metadata {
                definition(name: "Test Driver", namespace: "test") {
                    capability "Switch"
                }
            }
            """;

    /** what opening a Hubitat file does, and waits for it */
    public static void loadStubs(Project project) {
        HubitatStubsLoader.getInstance(project).activate();
        waitForStubs(project);
    }

    private static void waitForStubs(Project project) {
        PlatformTestUtil.waitWithEventsDispatching("stubs not loaded", () -> HubitatStubs.getRoot(project) != null, 30);
    }

    @Override
    protected void setUp() throws Exception {
        super.setUp();
        // the test project is shared with the other test classes
        HubitatStubsLoader.getInstance(getProject()).deactivateForTest();
    }

    /** other projects, Groovy ones included: no library to index, no classes, nothing in completion */
    public void testNothingWithoutHubitatFile() throws Exception {
        myFixture.configureByText("Plain.java", "class Plain {}");
        myFixture.doHighlighting();
        myFixture.configureByText("plain.groovy", "def x = new HubAct<caret>");
        myFixture.doHighlighting();
        // time for a load that shouldn't have started
        long end = System.currentTimeMillis() + 500;
        while (System.currentTimeMillis() < end) {
            PlatformTestUtil.dispatchAllEventsInIdeEventQueue();
            Thread.sleep(10);
        }

        assertNull(HubitatStubs.getRoot(getProject()));
        assertFalse(hasStubsLibrary());
        assertEmpty(new HubitatStubsShortNamesCache(getProject()).getAllClassNames());
        assertNull(JavaPsiFacade.getInstance(getProject()).findPackage("hubitat"));
        // not even from the second invocation, which searches every library
        myFixture.complete(CompletionType.BASIC, 2);
        List<String> strings = myFixture.getLookupElementStrings();
        if (strings != null) assertDoesntContain(strings, "HubAction");
        assertFalse(myFixture.getEditor().getDocument().getText().contains("hubitat"));
    }

    public void testLoadedWhenHubitatFileIsOpened() {
        myFixture.configureByText("driver.groovy", DRIVER);
        waitForStubs(getProject());
        assertTrue(hasStubsLibrary());
        assertNotNull(JavaPsiFacade.getInstance(getProject()).findClass("hubitat.device.HubAction",
                GlobalSearchScope.allScope(getProject())));
    }

    /** a new file: opened empty, then the definition is typed or pasted in */
    public void testLoadedWhenFileBecomesHubitat() {
        myFixture.configureByText("new.groovy", "<caret>");
        myFixture.doHighlighting();
        assertNull(HubitatStubs.getRoot(getProject()));
        myFixture.type("definition(name: \"x\", namespace: \"y\")\n");
        PsiDocumentManager.getInstance(getProject()).commitAllDocuments();
        // what highlighting does first. NOTE: not doHighlighting(), which fails when the stubs show up during it
        myFixture.getFile().getResolveScope();
        waitForStubs(getProject());
    }

    /** the quick check that skips every other lookup has to know all of the stubs' packages */
    public void testMayContain() {
        loadStubs(getProject());
        VirtualFile root = HubitatStubs.getLoadedRoot();
        List<String> classes = new ArrayList<>();
        VfsUtilCore.iterateChildrenRecursively(root, null, file -> {
            if (!file.isDirectory()) {
                classes.add(VfsUtilCore.getRelativePath(file, root).replace(".java", "").replace('/', '.'));
            }
            return true;
        });
        assertTrue("stubs: " + classes.size(), classes.size() > 1000);
        for (String name : classes) assertTrue(name, HubitatStubs.mayContain(name));

        assertTrue(HubitatStubs.mayContain("com"));
        assertTrue(HubitatStubs.mayContain("hubitat"));
        for (String name : List.of("java.util.List", "com.acme.Foo", "com.hubitatx.Foo", "hubitatx", "hub", "")) {
            assertFalse(name, HubitatStubs.mayContain(name));
        }
    }

    public void testUnpack() throws Exception {
        Path dir = Files.createTempDirectory("hubitat-stubs-test");
        try {
            Path old = Files.writeString(dir.resolve("stubs-0123456789abcdef.zip"), "an earlier version");
            Path archive = HubitatStubs.unpack(dir);
            assertFalse("earlier version deleted", Files.exists(old));
            assertEquals(List.of(archive), list(dir));

            // second time: used as is
            Object modified = Files.getLastModifiedTime(archive);
            assertEquals(archive, HubitatStubs.unpack(dir));
            assertEquals(modified, Files.getLastModifiedTime(archive));

            // every stub, unchanged
            Path sources = Path.of("src/stubs/java");
            List<Path> expected;
            try (Stream<Path> files = Files.walk(sources)) {
                expected = files.filter(file -> file.toString().endsWith(".java")).toList();
            }
            try (ZipFile zip = new ZipFile(archive.toFile())) {
                assertEquals(expected.size(), zip.size());
                for (Path file : expected) {
                    ZipEntry entry = zip.getEntry(sources.relativize(file).toString().replace('\\', '/'));
                    assertNotNull(file.toString(), entry);
                    assertEquals(Files.readString(file), new String(zip.getInputStream(entry).readAllBytes(), StandardCharsets.UTF_8));
                }
            }
        } finally {
            for (Path file : list(dir)) Files.delete(file);
            Files.delete(dir);
        }
    }

    private static List<Path> list(Path dir) throws Exception {
        try (Stream<Path> files = Files.list(dir)) {
            return files.toList();
        }
    }

    private boolean hasStubsLibrary() {
        return AdditionalLibraryRootsProvider.EP_NAME.getExtensionList().stream()
                .filter(provider -> provider instanceof HubitatStubsLibraryProvider)
                .map(provider -> provider.getAdditionalProjectLibraries(getProject()))
                .anyMatch(libraries -> !((Collection<?>) libraries).isEmpty());
    }
}
