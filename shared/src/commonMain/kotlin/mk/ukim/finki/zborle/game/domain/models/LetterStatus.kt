package mk.ukim.finki.zborle.game.domain.models

import kotlinx.serialization.Serializable

/**
 * Enum representing the possible statuses of a letter in the Zborle game.
 */
@Serializable
enum class LetterStatus {

    /**
     * Indicates that the letter is correctly placed.
     */
    CORRECT,

    /**
     * Indicates that the letter is present in the word, but it is in the wrong position.
     */
    PARTIALLY_CORRECT,

    /**
     * Indicates that the letter is absent in the word.
     */
    NOT_CORRECT,

    /**
     * Indicates neutral status of the letter, when the guess is not submitted.
     */
    DEFAULT;

    /**
     * Maps the status to [LetterStatus].
     */
    companion object {
        fun getStatus(status: String) = entries.find { it.name == status } ?: DEFAULT
    }

}