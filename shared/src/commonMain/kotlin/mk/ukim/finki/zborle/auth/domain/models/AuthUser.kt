package mk.ukim.finki.zborle.auth.domain.models

/**
 * Represents an authenticated USER.
 *
 * @property uid Unique identifier of the USER.
 * @property email Email address of the USER.
 * @property displayName Display name of the USER.
 * @property isEmailVerified Whether the USER's email address is verified.
 */
data class AuthUser(
    val uid: String,
    val email: String?,
    val displayName: String?,
    val isEmailVerified: Boolean,
)
