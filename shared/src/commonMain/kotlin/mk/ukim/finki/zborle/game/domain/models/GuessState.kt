package mk.ukim.finki.zborle.game.domain.models

import kotlinx.serialization.Serializable

/**
 * Represents a word guessed by the player and its evaluation results.
 *
 * @property word The word entered by the player.
 * @property results The evaluation result for each letter, or `null` if the guess
 * has not yet been evaluated.
 */
@Serializable
data class GuessState(
    val word: String,
    val results: List<LetterResult>,
) {
    /**
     * Indicates whether the guess has been evaluated.
     */
    val isEvaluated: Boolean
        get() = results != null
}

/**
 * Type alias representing the list of guesses submitted during a game.
 */
typealias GuessAttempts = List<GuessState>

/**
 * Type alias representing example guesses displayed in the game instructions.
 */
typealias GuessExamples = List<GuessState>