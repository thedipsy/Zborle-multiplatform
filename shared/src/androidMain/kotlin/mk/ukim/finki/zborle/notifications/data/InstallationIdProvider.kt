package mk.ukim.finki.zborle.notifications.data

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.stringPreferencesKey
import kotlinx.coroutines.flow.first

/**
 * Provides access to the Firebase installation ID stored locally
 * in Android SharedPreferences.
 *
 * @param dataStore DataStore instance used to persist the id.
 */
class InstallationIdProvider(
    private val dataStore: DataStore<Preferences>,
) {
    /**
     * Retrieves the stored Firebase installation ID.
     *
     * @return The installation ID if available, or null if it has not been stored.
     */
    suspend fun getInstallationId(): String? = dataStore.data.first()[installationIdKey]

    companion object {
        private val installationIdKey = stringPreferencesKey("firebase_installation_id")
    }
}