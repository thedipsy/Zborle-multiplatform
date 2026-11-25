package mk.ukim.finki.zborle.game.presentation.uistate

import mk.ukim.finki.zborle.game.domain.models.GuessExamples
import mk.ukim.finki.zborle.statistics.domain.model.PlayerStatistics
import org.jetbrains.compose.resources.StringResource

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


    sealed interface Statistics : DialogState {

        data object Loading : Statistics

        /**
         * Represents the state of the statistics dialog, showing game performance details.
         */
        data class Content(val statistics: PlayerStatistics) : Statistics

        data class Error(val message: StringResource): Statistics
    }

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