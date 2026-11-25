package mk.ukim.finki.zborle.game.domain

import mk.ukim.finki.zborle.game.domain.models.GameSyncResult
import mk.ukim.finki.zborle.game.domain.models.SavedGameProgress

interface GameProgressRepository {

    /**
     * Saves the USER's game progress for the specified day.
     *
     * @param userId Unique identifier of the USER.
     * @param dayId Identifier of the game day.
     * @param progress Game progress to persist.
     */
    suspend fun saveProgress(userId: String, dayId: Long, progress: SavedGameProgress)

    /**
     * Loads the USER's saved progress for the current day.
     *
     * @param userId Unique identifier of the USER.
     * @param dayId Identifier of the game day.
     * @return The saved game progress, or `null` if no progress exists.
     */
    suspend fun loadProgress(userId: String, dayId: Long): SavedGameProgress?

    /**
     * Removes the USER's saved game progress for the specified day.
     *
     * @param userId Unique identifier of the USER.
     * @param dayId Identifier of the game day.
     */
    suspend fun clearProgress(userId: String, dayId: Long)

    /**
     * Synchronizes locally saved game progress with the backend
     * for the specified user and game day.
     *
     * @param userId Unique identifier of the user.
     * @param dayId Identifier of the game day.
     * @return [GameSyncResult] representing the outcome of synchronization.
     */
    suspend fun syncProgress(
        userId: String,
        dayId: Long,
    ): GameSyncResult
}