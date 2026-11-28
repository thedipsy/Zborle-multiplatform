package mk.ukim.finki.zborle.core.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences

/**
 * Creates a DataStore instance for Android.
 *
 * @param context Application context used to determine the storage path.
 * @return A DataStore instance for persisting preferences.
 */
fun createAndroidDataStore(
    context: Context,
): DataStore<Preferences> =
    createDataStore {
        context.filesDir.resolve(DATA_STORE_FILE_NAME).absolutePath
    }

/**
 * Creates a DataStore instance for notifications.
 *
 * @param context Application context used to determine the storage path.
 * @return A DataStore instance for persisting preferences.
 */
fun createNotificationsDataStore(
    context: Context,
): DataStore<Preferences> =
    createDataStore {
        context.filesDir.resolve(NOTIFICATIONS_DATA_STORE_FILE_NAME).absolutePath
    }