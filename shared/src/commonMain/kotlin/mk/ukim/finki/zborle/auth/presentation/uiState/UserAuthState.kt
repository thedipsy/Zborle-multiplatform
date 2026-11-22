package mk.ukim.finki.zborle.auth.presentation.uiState

/**
 * Represents the current authentication status of the USER.
 */
sealed interface UserAuthState {

    /** Indicates that the authentication state is being determined. */
    data object Loading : UserAuthState

    /** Indicates that no USER is currently authenticated. */
    data object Unauthenticated : UserAuthState

    /**
     * Represents an authenticated USER.
     *
     * @property userId Unique identifier of the authenticated USER.
     * @property email Email address of the USER, if available.
     * @property isVerified Whether the USER's email address is verified.
     */
    data class Authenticated(
        val userId: String,
        val email: String?,
        val isVerified: Boolean,
    ) : UserAuthState
}
