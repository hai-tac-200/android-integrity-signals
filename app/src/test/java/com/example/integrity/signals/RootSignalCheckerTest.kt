package com.example.integrity.signals

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.IOException

class RootSignalCheckerTest {

    @Test
    fun isTestKeys_returnsTrue_whenTagsIsTestKeys() {
        assertTrue(RootSignalChecker.isTestKeys("test-keys"))
    }

    @Test
    fun isTestKeys_returnsTrue_whenTagsContainsTestKeys() {
        assertTrue(RootSignalChecker.isTestKeys("dev-keys,test-keys"))
    }

    @Test
    fun isTestKeys_returnsFalse_whenTagsIsReleaseKeys() {
        assertFalse(RootSignalChecker.isTestKeys("release-keys"))
    }

    @Test
    fun isTestKeys_returnsFalse_whenTagsIsNull() {
        assertFalse(RootSignalChecker.isTestKeys(null))
    }

    @Test
    fun isTestKeys_returnsFalse_whenTagsIsEmpty() {
        assertFalse(RootSignalChecker.isTestKeys(""))
    }

    @Test
    fun checkPaths_returnsDetectedTrueAndMatchedPath_whenFileExists() {
        val signal = RootSignalChecker.checkPaths(
            signalName = "su_binary",
            paths = SU_PATHS,
            pathExists = { path -> path == "/system/xbin/su" }
        )

        assertEquals("su_binary", signal.name)
        assertTrue(signal.detected)
        assertEquals("/system/xbin/su", signal.detail)
        assertTrue(signal.timestampMs > 0L)
    }

    @Test
    fun checkPaths_returnsDetectedFalseAndCountDetail_whenNoFileExists() {
        val signal = RootSignalChecker.checkPaths(
            signalName = "magisk_path",
            paths = MAGISK_PATHS,
            pathExists = { false }
        )

        assertEquals("magisk_path", signal.name)
        assertFalse(signal.detected)
        assertEquals("not found in 3 paths", signal.detail)
    }

    @Test
    fun checkPaths_handlesSecurityException_withoutCrashing() {
        val signal = RootSignalChecker.checkPaths(
            signalName = "su_binary",
            paths = SU_PATHS,
            pathExists = { throw SecurityException("SELinux access denied") }
        )

        assertFalse(signal.detected)
        assertTrue(signal.detail.contains("SELinux access denied"))
    }

    @Test
    fun checkPaths_handlesIOException_withoutCrashing() {
        val signal = RootSignalChecker.checkPaths(
            signalName = "magisk_path",
            paths = MAGISK_PATHS,
            pathExists = { throw IOException("I/O error reading directory") }
        )

        assertFalse(signal.detected)
        assertTrue(signal.detail.contains("I/O error reading directory"))
    }
}
