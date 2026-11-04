package mk.ukim.finki.zborle.game.domain

/**
 * Use case for loading the user's daily game progress.
 *
 * @property repository Repository used to retrieve saved game progress.
 */
class LoadProgressUseCase(
    private val repository: GameProgressRepository,
) {

    /**
     * Loads the user's saved progress for the current day.
     *
     * @param userId Unique identifier of the user.
     * @return The saved game progress, or `null` if no progress exists.
     */
    suspend operator fun invoke(userId: String) =
        repository.loadProgress(userId)
}