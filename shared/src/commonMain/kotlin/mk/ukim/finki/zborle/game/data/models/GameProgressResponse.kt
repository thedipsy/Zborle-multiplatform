package mk.ukim.finki.zborle.game.data.models

import kotlinx.serialization.Serializable

@Serializable
data class GameProgressResponse(
    val gameDate: String,
    val originDeviceId: String,
    val revision: Long,
    val guesses: List<String>,
    val status: String,
    val readOnly: Boolean,
)