package mk.ukim.finki.zborle.game.data

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import kotlinx.coroutines.flow.first
import kotlinx.serialization.json.Json
import mk.ukim.finki.zborle.game.domain.GameProgressRepository
import mk.ukim.finki.zborle.game.domain.models.SavedGameProgress
import mk.ukim.finki.zborle.game.utils.getCurrentDayId

/**
 * Default implementation of [GameProgressRepository].
 *
 * Persists game progress locally using DataStore Preferences.
 * Progress is stored separately for each user and day,
 * allowing users to resume their daily game.
 *
 * @property dataStore DataStore instance used to persist game progress.
 */
class GameProgressDefaultRepository(
    private val dataStore: DataStore<Preferences>,
) : GameProgressRepository {

    private val json = Json

    private fun progressKey(userId: String, dayId: Long) =
        stringPreferencesKey("game_progress_${userId}_${dayId}")

    /**
     * Saves the user's game progress for the specified day.
     *
     * @param userId Unique identifier of the user.
     * @param dayId Identifier of the game day.
     * @param progress Game progress to persist.
     */
    override suspend fun saveProgress(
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
     * Loads the user's saved progress for the current day.
     *
     * @param userId Unique identifier of the user.
     * @return The saved game progress, or `null` if no progress exists.
     */
    override suspend fun loadProgress(userId: String): SavedGameProgress? {
        val dayId = getCurrentDayId()
        val saved = dataStore.data.first()[progressKey(userId, dayId)] ?: return null

        val progress = json.decodeFromString<SavedGameProgress>(saved)

        return progress
    }

    /**
     * Removes the user's saved game progress for the specified day.
     *
     * @param userId Unique identifier of the user.
     * @param dayId Identifier of the game day.
     */
    override suspend fun clearProgress(userId: String, dayId: Long) {
        dataStore.edit { preferences ->
            preferences.remove(progressKey(userId, dayId))
        }
    }
}