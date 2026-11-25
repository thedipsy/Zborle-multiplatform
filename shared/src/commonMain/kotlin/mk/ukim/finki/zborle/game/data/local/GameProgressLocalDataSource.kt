package mk.ukim.finki.zborle.game.data.local

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import kotlinx.coroutines.flow.first
import kotlinx.serialization.json.Json
import mk.ukim.finki.zborle.game.domain.models.SavedGameProgress

/**
 * Local data source responsible for storing and managing daily game progress.
 *
 * @param dataStore DataStore instance used to persist game progress.
 */
class GameProgressLocalDataSource(
    private val dataStore: DataStore<Preferences>,
) {
    private val json = Json {
        ignoreUnknownKeys = true
    }

    private fun progressKey(userId: String, dayId: Long) =
        stringPreferencesKey("game_progress_${userId}_${dayId}")

    /**
     * Saves the user's game progress for the specified day.
     *
     * @param userId Unique identifier of the user.
     * @param dayId Identifier of the game day.
     * @param progress Game progress to persist.
     */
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

    /**
     * Retrieves previously saved game progress for the specified user and day.
     *
     * @param userId Unique identifier of the user.
     * @param dayId Identifier of the game day.
     * @return Saved game progress, or null if no progress exists.
     */
    suspend fun loadProgress(
        userId: String,
        dayId: Long,
    ): SavedGameProgress? {
        val saved = dataStore.data.first()[
            progressKey(userId, dayId)
        ] ?: return null

        return json.decodeFromString<SavedGameProgress>(saved)
    }

    /**
     * Removes the saved game progress for the specified user and day.
     *
     * @param userId Unique identifier of the user.
     * @param dayId Identifier of the game day.
     */
    suspend fun clearProgress(userId: String, dayId: Long) {
        dataStore.edit { preferences ->
            preferences.remove(progressKey(userId, dayId))
        }
    }
}