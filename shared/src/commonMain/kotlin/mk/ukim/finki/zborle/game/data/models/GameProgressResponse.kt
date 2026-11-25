package mk.ukim.finki.zborle.game.data.models

import kotlinx.serialization.Serializable

/**
 * Represents the game progress data returned by the backend.
 *
 * @property gameDate Date of the daily game.
 * @property originDeviceId Unique identifier of the device that owns the game.
 * @property revision Current server revision used for synchronization.
 * @property guesses List of submitted guesses.
 * @property status Current status of the game.
 * @property readOnly Indicates whether the current device can only view the game progress.
 */
@Serializable
data class GameProgressResponse(
    val gameDate: String,
    val originDeviceId: String,
    val revision: Long,
    val guesses: List<String>,
    val status: String,
    val readOnly: Boolean,
)