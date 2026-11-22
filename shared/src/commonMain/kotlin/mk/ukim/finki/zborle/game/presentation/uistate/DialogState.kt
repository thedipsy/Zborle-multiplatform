package mk.ukim.finki.zborle.game.presentation.uistate

import mk.ukim.finki.zborle.game.domain.models.GuessExamples

/**
 * Sealed interface representing different dialog states in the Zborle game.
 */
sealed interface DialogState {
    /** Represents the game-over dialog state. */
    data object GameOver : DialogState

    /** Represents the dialog state when the word has already been guessed. */
    data object AlreadyGuessed : DialogState

    /** Represents the dialog state for winning the game. */
    data object Congratulations : DialogState

    /** Represents the dialog state for explaining the game rules. */
    data class HowToPlay(val guessExamples: GuessExamples) : DialogState

    /**
     * Represents the state of the statistics dialog, showing game performance details.
     *
     * @property gamesPlayed The number of games played.
     * @property gamesWon The number of games won.
     * @property winPercentage The win percentage of the player.
     * @property averageAttempts The average number of attempts per game.
     */
    data class StatisticsDialogState(
        val gamesPlayed: String? = null,
        val gamesWon: String? = null,
        val winPercentage: String? = null,
        val averageAttempts: String? = null
    ) : DialogState

    /**
     * Represents the state of the profile dialog.
     *
     * @property name The USER's name.
     * @property email The USER's email.
     */
    data class Profile(
        val name: String?,
        val email: String?,
    ) : DialogState
}