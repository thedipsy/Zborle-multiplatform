@file:OptIn(ExperimentalForeignApi::class)

package mk.ukim.finki.zborle.core.data.local

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import kotlinx.cinterop.ExperimentalForeignApi
import platform.Foundation.NSDocumentDirectory
import platform.Foundation.NSFileManager
import platform.Foundation.NSUserDomainMask

/**
 * Creates a DataStore instance for iOS.
 *
 * @return A DataStore instance for persisting preferences.
 * @throws IllegalStateException If the iOS documents directory cannot be located.
 */
fun createIosDataStore(): DataStore<Preferences> =
    createDataStore {
        val directory = NSFileManager.defaultManager
            .URLForDirectory(
                directory = NSDocumentDirectory,
                inDomain = NSUserDomainMask,
                appropriateForURL = null,
                create = true,
                error = null,
            )
            ?.path ?: error("Unable to find iOS documents directory")

        "$directory/$DATA_STORE_FILE_NAME"
    }