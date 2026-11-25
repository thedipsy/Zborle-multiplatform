package mk.ukim.finki.zborle.game.domain.models

/**
 * Represents the current guess being entered by the player.
 *
 * @property word Current word entered by the player.
 * @property isComplete Indicates whether the word has reached
 * the required length defined by [GameRules.WORD_LENGTH].
 */
data class CurrentGuessState(
    val word: String = "",
) {
    val isComplete: Boolean
        get() = word.length == GameRules.WORD_LENGTH
}