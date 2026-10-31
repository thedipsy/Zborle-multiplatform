package mk.ukim.finki.zborle.game.domain.models

/**
 * Defines the rules and constraints of a Zborle game.
 */
object GameRules {
    /** The number of letters required for each guess. */
    const val WORD_LENGTH = 5
    /** The maximum number of guesses allowed per game. */
    const val MAX_ATTEMPTS = 6
}