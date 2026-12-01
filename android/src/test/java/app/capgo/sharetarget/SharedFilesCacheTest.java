package app.capgo.sharetarget;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.io.File;
import java.io.IOException;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.TemporaryFolder;

public class SharedFilesCacheTest {

    private static final long NOW = 1_800_000_000_000L;

    @Rule
    public TemporaryFolder tmp = new TemporaryFolder();

    private File copy(File dir, String name, long ageMs) throws IOException {
        File f = new File(dir, name);
        assertTrue(f.createNewFile());
        assertTrue(f.setLastModified(NOW - ageMs));
        return f;
    }

    @Test
    public void deletesCopiesOlderThanMaxAge() throws IOException {
        File dir = tmp.newFolder(SharedFilesCache.DIR_NAME);
        File old = copy(dir, "old.tmp", SharedFilesCache.MAX_AGE_MS + 60_000);
        File fresh = copy(dir, "fresh.tmp", 60_000);

        int deleted = SharedFilesCache.evictStale(dir, NOW, SharedFilesCache.MAX_AGE_MS, SharedFilesCache.MAX_COUNT);

        assertEquals(1, deleted);
        assertFalse(old.exists());
        assertTrue(fresh.exists());
    }

    @Test
    public void keepsOnlyNewestCopiesBeyondMaxCount() throws IOException {
        File dir = tmp.newFolder(SharedFilesCache.DIR_NAME);
        File[] files = new File[5];
        for (int i = 0; i < files.length; i++) {
            // files[0] is the oldest
            files[i] = copy(dir, "c" + i + ".tmp", (files.length - i) * 10_000L);
        }

        int deleted = SharedFilesCache.evictStale(dir, NOW, SharedFilesCache.MAX_AGE_MS, 3);

        assertEquals(2, deleted);
        assertFalse(files[0].exists());
        assertFalse(files[1].exists());
        assertTrue(files[2].exists());
        assertTrue(files[3].exists());
        assertTrue(files[4].exists());
    }

    @Test
    public void ignoresDirectoriesAndMissingDir() throws IOException {
        File dir = tmp.newFolder(SharedFilesCache.DIR_NAME);
        File sub = new File(dir, "sub");
        assertTrue(sub.mkdir());
        assertTrue(sub.setLastModified(NOW - SharedFilesCache.MAX_AGE_MS * 2));

        assertEquals(0, SharedFilesCache.evictStale(dir, NOW, SharedFilesCache.MAX_AGE_MS, 0));
        assertTrue(sub.exists());
        assertEquals(0, SharedFilesCache.evictStale(new File(dir, "missing"), NOW, SharedFilesCache.MAX_AGE_MS, 0));
    }
}
