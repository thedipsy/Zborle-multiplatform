package mk.ukim.finki.zborle.auth.presentation.uiState

/**
 * Represents the current authentication status of the user.
 */
sealed interface UserAuthState {

    /** Indicates that the authentication state is being determined. */
    data object Loading : UserAuthState

    /** Indicates that no user is currently authenticated. */
    data object Unauthenticated : UserAuthState

    /**
     * Represents an authenticated user.
     *
     * @property userId Unique identifier of the authenticated user.
     * @property email Email address of the user, if available.
     * @property isVerified Whether the user's email address is verified.
     */
    data class Authenticated(
        val userId: String,
        val email: String?,
        val isVerified: Boolean,
    ) : UserAuthState
}
