package app.ocmobile

import app.ocmobile.runtime.Downloader
import app.ocmobile.runtime.Storage
import app.ocmobile.runtime.StorageUse
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File
import java.nio.file.Files

/** Layer 3: the sandbox's disk accounting and download integrity. */
class RuntimeLayerTest {
    @Test fun storageUseSplitsOnlyWhatCanBeFreed() {
        val u = StorageUse(opencode = 100, previous = 20, aptCache = 30, home = 40, system = 10)
        assertEquals(200L, u.total)
        assertEquals(50L, u.freeable)
    }

    @Test fun sizeCountsRegularFilesWithoutFollowingLinks() {
        val dir = Files.createTempDirectory("oc-storage").toFile()
        try {
            val nested = File(dir, "nested")
            assertTrue(nested.mkdirs())
            File(nested, "data.txt").writeText("12345")
            Files.createSymbolicLink(File(dir, "link").toPath(), nested.toPath())
            assertEquals(5L, Storage.size(dir))
            assertEquals(0L, Storage.size(File(dir, "missing")))
            assertTrue(Storage.APT_SLIM.contains("Keep-Downloaded-Packages"))
            assertTrue(Storage.APT_SLIM.contains("GzipIndexes"))
        } finally {
            dir.deleteRecursively()
        }
    }

    @Test fun digestOfDownloadedBytesIsStable() {
        val dir = Files.createTempDirectory("oc-download").toFile()
        try {
            val f = File(dir, "payload.bin")
            f.writeBytes("abc".toByteArray())
            assertEquals("ba7816bf8f01cfea414140de5dae2223b00361a396177a9cb410ff61f20015ad", Downloader.sha256Of(f))
        } finally {
            dir.deleteRecursively()
        }
    }
}
