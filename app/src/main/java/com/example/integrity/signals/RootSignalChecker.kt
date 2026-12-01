package com.example.integrity.signals

import android.os.Build
import java.io.File
import java.io.IOException

private const val SIGNAL_SU_BINARY = "su_binary"
private const val SIGNAL_MAGISK_PATH = "magisk_path"
private const val SIGNAL_TEST_KEYS_BUILD = "test_keys_build"
private const val TEST_KEYS_TOKEN = "test-keys"

internal val SU_PATHS = listOf(
    "/system/bin/su",
    "/system/xbin/su",
    "/sbin/su",
    "/system/su",
    "/data/local/xbin/su",
    "/data/local/bin/su"
)

internal val MAGISK_PATHS = listOf(
    "/sbin/.magisk",
    "/data/adb/magisk",
    "/data/adb/modules"
)

object RootSignalChecker {

    fun check(): List<Signal> {
        val tags = Build.TAGS
        return listOf(
            checkPaths(
                signalName = SIGNAL_SU_BINARY,
                paths = SU_PATHS
            ),
            checkPaths(
                signalName = SIGNAL_MAGISK_PATH,
                paths = MAGISK_PATHS
            ),
            Signal(
                name = SIGNAL_TEST_KEYS_BUILD,
                detected = isTestKeys(tags),
                detail = tags ?: "null",
                timestampMs = System.currentTimeMillis()
            )
        )
    }

    fun isTestKeys(tags: String?): Boolean {
        return tags?.contains(TEST_KEYS_TOKEN) == true
    }

    fun checkPaths(
        signalName: String,
        paths: List<String>,
        pathExists: (String) -> Boolean = { path -> File(path).exists() }
    ): Signal {
        return try {
            val foundPath = paths.firstOrNull { path -> pathExists(path) }
            if (foundPath != null) {
                Signal(
                    name = signalName,
                    detected = true,
                    detail = foundPath,
                    timestampMs = System.currentTimeMillis()
                )
            } else {
                Signal(
                    name = signalName,
                    detected = false,
                    detail = "not found in ${paths.size} paths",
                    timestampMs = System.currentTimeMillis()
                )
            }
        } catch (e: SecurityException) {
            Signal(
                name = signalName,
                detected = false,
                detail = e.message ?: "SecurityException",
                timestampMs = System.currentTimeMillis()
            )
        } catch (e: IOException) {
            Signal(
                name = signalName,
                detected = false,
                detail = e.message ?: "IOException",
                timestampMs = System.currentTimeMillis()
            )
        }
    }
}
