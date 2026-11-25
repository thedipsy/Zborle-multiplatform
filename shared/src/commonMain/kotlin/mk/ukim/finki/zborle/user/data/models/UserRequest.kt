package mk.ukim.finki.zborle.user.data.models

import kotlinx.serialization.Serializable

/**
 * Represents the request body for creating a user profile in the backend.
 *
 * @property displayName Display name of the user.
 */
@Serializable
class UserRequest(val displayName: String)