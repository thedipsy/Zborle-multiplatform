package mk.ukim.finki.zborle.game.data.local

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

class DeviceIdProvider(
    private val dataStore: DataStore<Preferences>,
) {
    private val deviceIdKey = stringPreferencesKey("device_id")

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
}