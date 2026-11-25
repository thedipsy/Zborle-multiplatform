package mk.ukim.finki.zborle.game.data.local

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import kotlinx.coroutines.flow.first
import kotlinx.serialization.json.Json
import mk.ukim.finki.zborle.game.domain.models.SavedGameProgress

class GameProgressLocalDataSource(
    private val dataStore: DataStore<Preferences>,
) {
    private val json = Json {
        ignoreUnknownKeys = true
    }

    private fun progressKey(userId: String, dayId: Long) =
        stringPreferencesKey("game_progress_${userId}_${dayId}")

    suspend fun saveProgress(
        userId: String,
        dayId: Long,
        progress: SavedGameProgress,
    ) {
        dataStore.edit { preferences ->
            preferences[progressKey(userId, dayId)] =
                json.encodeToString(progress)
        }
    }

    suspend fun loadProgress(
        userId: String,
        dayId: Long,
    ): SavedGameProgress? {
        val saved = dataStore.data.first()[
            progressKey(userId, dayId)
        ] ?: return null

        return json.decodeFromString<SavedGameProgress>(saved)
    }

    suspend fun clearProgress(userId: String, dayId: Long) {
        dataStore.edit { preferences ->
            preferences.remove(progressKey(userId, dayId))
        }
    }
}