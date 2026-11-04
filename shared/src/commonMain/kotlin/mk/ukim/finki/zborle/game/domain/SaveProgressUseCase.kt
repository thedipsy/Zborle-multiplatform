package mk.ukim.finki.zborle.game.domain

import mk.ukim.finki.zborle.game.domain.models.GameStatus
import mk.ukim.finki.zborle.game.domain.models.GuessState
import mk.ukim.finki.zborle.game.domain.models.SavedGameProgress
import mk.ukim.finki.zborle.game.utils.getCurrentDayId

/**
 * Use case for saving the user's daily game progress.
 *
 * @property repository Repository used to persist game progress.
 */
class SaveProgressUseCase(
    private val repository: GameProgressRepository,
) {

    /**
     * Saves the user's game progress for the current day.
     *
     * @param userId Unique identifier of the user.
     * @param guesses List of guesses made during the game.
     * @param gameStatus Current status of the game.
     */
    suspend operator fun invoke(
        userId: String,
        guesses: List<GuessState>,
        gameStatus: GameStatus,
    ) {
        repository.saveProgress(
            userId = userId,
            dayId = getCurrentDayId(),
            progress = SavedGameProgress(
                guesses = guesses,
                status = gameStatus,
            )
        )
    }
}