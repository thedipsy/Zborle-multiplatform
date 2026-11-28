package mk.ukim.finki.zborle.core.data.local

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.datastore.preferences.core.Preferences
import okio.Path.Companion.toPath

/**
 * File name used to store application preferences.
 */
const val DATA_STORE_FILE_NAME = "zborle.preferences_pb"

/**
 * File name used to store application preferences.
 */
const val NOTIFICATIONS_DATA_STORE_FILE_NAME = "zborle_notifications.preferences_pb"
/**
 * Creates a platform-independent DataStore instance for preferences.
 *
 * @param producePath Function that provides the absolute path to the DataStore file.
 * @return A DataStore instance for persisting preferences.
 */
fun createDataStore(
    producePath: () -> String,
): DataStore<Preferences> =
    PreferenceDataStoreFactory.createWithPath(
        produceFile = { producePath().toPath() }
    )