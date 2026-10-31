package mk.ukim.finki.zborle.auth.domain.models

/**
 * Represents an authenticated user.
 *
 * @property uid Unique identifier of the user.
 * @property email Email address of the user.
 * @property displayName Display name of the user.
 * @property isEmailVerified Whether the user's email address is verified.
 */
data class AuthUser(
    val uid: String,
    val email: String?,
    val displayName: String?,
    val isEmailVerified: Boolean,
)
