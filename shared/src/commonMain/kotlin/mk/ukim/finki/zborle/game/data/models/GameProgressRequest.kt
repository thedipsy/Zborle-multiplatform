package mk.ukim.finki.zborle.game.data.models

import kotlinx.serialization.Serializable

@Serializable
data class GameProgressRequest(
    val deviceId: String,
    val revision: Long,
    val guesses: List<String>,
)