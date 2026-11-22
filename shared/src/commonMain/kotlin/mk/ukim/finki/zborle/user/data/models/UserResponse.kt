package mk.ukim.finki.zborle.user.data.models

import kotlinx.serialization.Serializable

@Serializable
data class UserResponse(
    val uid: String,
    val displayName: String,
)