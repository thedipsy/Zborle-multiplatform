package mk.ukim.finki.zborle.notifications.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import mk.ukim.finki.zborle.core.data.local.createNotificationsDataStore

/**
 * Provides a singleton DataStore instance for notification preferences.
 */
object NotificationDataStore {

    @Volatile
    private var instance: DataStore<Preferences>? = null

    fun get(context: Context): DataStore<Preferences> =
        instance ?: synchronized(this) {
            instance ?: createNotificationsDataStore(context.applicationContext)
                .also { instance = it }
        }
}