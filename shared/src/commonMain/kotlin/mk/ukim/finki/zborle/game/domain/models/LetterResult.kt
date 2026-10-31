package mk.ukim.finki.zborle.game.domain.models

/**
 * Represents the evaluation result of a single letter in a guess.
 *
 * @property letter The guessed letter.
 * @property status The evaluation status of the letter.
 */
data class LetterResult(
    val letter: Char,
    val status: LetterStatus,
)