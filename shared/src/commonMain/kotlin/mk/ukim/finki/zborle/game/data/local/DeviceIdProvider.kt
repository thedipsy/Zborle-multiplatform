package mk.ukim.finki.zborle.game.data.local

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

/**
 * Provides a unique identifier for the user's device.
 *
 * @param dataStore DataStore instance used to persist the identifier.
 */
class DeviceIdProvider(
    private val dataStore: DataStore<Preferences>,
) {

    /**
     * Retrieves the stored device identifier or generates a new one.
     *
     * @return The unique identifier associated with the user's device.
     */
    @OptIn(ExperimentalUuidApi::class)
    suspend fun getDeviceId(): String {
        var deviceId = ""

        dataStore.edit { preferences ->
            deviceId = preferences[deviceIdKey]
                ?: Uuid.random().toString().also {
                    preferences[deviceIdKey] = it
                }
        }

        return deviceId
    }

    companion object {
        private val deviceIdKey = stringPreferencesKey("device_id")
    }
}