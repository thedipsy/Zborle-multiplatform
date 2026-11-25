package mk.ukim.finki.zborle.game.domain

import mk.ukim.finki.zborle.game.utils.getCurrentDayId

/**
 * Use case for loading the USER's daily game progress.
 *
 * @property repository Repository used to retrieve saved game progress.
 */
class LoadProgressUseCase(
    private val repository: GameProgressRepository,
) {

    /**
     * Loads the USER's saved progress for the current day.
     *
     * @param userId Unique identifier of the USER.
     * @return The saved game progress, or `null` if no progress exists.
     */
    suspend operator fun invoke(userId: String) =
        repository.loadProgress(
            userId = userId,
            dayId = getCurrentDayId(),
        )
}