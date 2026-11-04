package mk.ukim.finki.zborle.game.domain

import mk.ukim.finki.zborle.game.domain.models.SavedGameProgress

interface GameProgressRepository {

    /**
     * Saves the user's game progress for the specified day.
     *
     * @param userId Unique identifier of the user.
     * @param dayId Identifier of the game day.
     * @param progress Game progress to persist.
     */
    suspend fun saveProgress(userId: String, dayId: Long, progress: SavedGameProgress)

    /**
     * Loads the user's saved progress for the current day.
     *
     * @param userId Unique identifier of the user.
     * @return The saved game progress, or `null` if no progress exists.
     */
    suspend fun loadProgress(userId: String): SavedGameProgress?

    /**
     * Removes the user's saved game progress for the specified day.
     *
     * @param userId Unique identifier of the user.
     * @param dayId Identifier of the game day.
     */
    suspend fun clearProgress(userId: String, dayId: Long)
}