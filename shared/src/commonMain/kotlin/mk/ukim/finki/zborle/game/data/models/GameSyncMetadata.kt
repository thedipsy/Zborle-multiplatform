package mk.ukim.finki.zborle.game.data.models

import kotlinx.serialization.Serializable

@Serializable
data class GameSyncMetadata(
    val deviceId: String,
    val serverRevision: Long
)