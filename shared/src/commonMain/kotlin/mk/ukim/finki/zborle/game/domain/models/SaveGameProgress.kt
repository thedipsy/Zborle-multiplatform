package mk.ukim.finki.zborle.game.domain.models

import kotlinx.serialization.Serializable

/**
 * Represents the saved state of a game session.
 *
 * @property guesses List of guesses made during the game.
 * @property status Current status of the game.
 */
@Serializable
data class SavedGameProgress(
    val guesses: List<GuessState>,
    val status: GameStatus,

    val revision: Long = 0L,
    val originDeviceId: String? = null,
    val readOnly: Boolean = false,
    val syncedGuesses: List<String> = emptyList(),
)