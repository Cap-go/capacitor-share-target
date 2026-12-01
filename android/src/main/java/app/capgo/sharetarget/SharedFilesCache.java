package app.capgo.sharetarget;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

/**
 * Housekeeping for the share copies kept under the cache directory {@code shared_files}.
 *
 * <p>Eviction runs once per plugin load, before any share of the new process is copied, so it never
 * deletes a copy whose path was already delivered to the app in the current process.
 */
final class SharedFilesCache {

    static final String DIR_NAME = "shared_files";
    static final long MAX_AGE_MS = 24L * 60 * 60 * 1000;
    static final int MAX_COUNT = 50;

    private SharedFilesCache() {}

    /**
     * Deletes copies older than {@code maxAgeMs}, then the oldest copies beyond {@code maxCount}.
     *
     * @return the number of deleted files
     */
    static int evictStale(File cacheDir, long now, long maxAgeMs, int maxCount) {
        File[] entries = cacheDir.listFiles();
        if (entries == null || entries.length == 0) {
            return 0;
        }

        int deleted = 0;
        List<File> retained = new ArrayList<>();
        for (File entry : entries) {
            if (!entry.isFile()) {
                continue;
            }
            if (now - entry.lastModified() > maxAgeMs) {
                if (entry.delete()) {
                    deleted++;
                }
            } else {
                retained.add(entry);
            }
        }

        if (retained.size() <= maxCount) {
            return deleted;
        }

        retained.sort((a, b) -> Long.compare(a.lastModified(), b.lastModified()));
        int toRemove = retained.size() - maxCount;
        for (int i = 0; i < toRemove; i++) {
            if (retained.get(i).delete()) {
                deleted++;
            }
        }
        return deleted;
    }
}
