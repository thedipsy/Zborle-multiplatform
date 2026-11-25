package mk.ukim.finki.zborle.game.data.models

import kotlinx.serialization.Serializable

/**
 * Represents the request body for synchronizing game progress with the backend.
 *
 * @property deviceId Unique identifier of the device submitting the progress.
 * @property revision Current server revision used for synchronization.
 * @property guesses List of submitted guesses.
 */
@Serializable
data class GameProgressRequest(
    val deviceId: String,
    val revision: Long,
    val guesses: List<String>,
)