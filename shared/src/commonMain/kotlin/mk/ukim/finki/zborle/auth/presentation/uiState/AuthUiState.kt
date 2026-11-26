package mk.ukim.finki.zborle.auth.presentation.uiState

import mk.ukim.finki.zborle.core.presentation.UiText
import org.jetbrains.compose.resources.StringResource

/**
 * Represents the UI state of the authentication screens.
 *
 * @property authState Current authentication status.
 * @property errorMessage Optional authentication error or feedback message.
 * @property isLoading Whether an authentication operation is in progress.
 * @property isGoogleLoading Whether Google authentication is in progress.
 * @property email Email input field state.
 * @property password Password input field state.
 */
sealed interface AuthUiState {

    val authState: UserAuthState
    val errorMessage: UiText?
    val isLoading: Boolean
    val isGoogleLoading: Boolean
    val email: TextField
    val password: TextField

    /**
     * Represents the login screen state.
     *
     * @property email Email input field state.
     * @property password Password input field state.
     * @property isLoading Whether email authentication is in progress.
     * @property isGoogleLoading Whether Google authentication is in progress.
     * @property authState Current authentication status.
     * @property errorMessage Optional error message.
     */
    data class Login(
        override val email: TextField = TextField.empty(),
        override val password: TextField = TextField.empty(),
        override val isLoading: Boolean = false,
        override val isGoogleLoading: Boolean = false,
        override val authState: UserAuthState = UserAuthState.Unauthenticated,
        override val errorMessage: UiText? = null,
    ) : AuthUiState {
        fun isInputValid() = email.isValid() && password.isValid()
    }


    /**
     * Represents the registration screen state.
     *
     * @property email Email input field state.
     * @property password Password input field state.
     * @property confirmPassword Password confirmation input field state.
     * @property isLoading Whether registration is in progress.
     * @property isGoogleLoading Whether Google authentication is in progress.
     * @property authState Current authentication status.
     * @property errorMessage Optional error message.
     */
    data class Register(
        override val email: TextField = TextField.empty(),
        override val password: TextField = TextField.empty(),
        val confirmPassword: TextField = TextField.empty(),
        override val isLoading: Boolean = false,
        override val isGoogleLoading: Boolean = false,
        override val authState: UserAuthState = UserAuthState.Unauthenticated,
        override val errorMessage: UiText? = null,
    ) : AuthUiState {
        fun isInputValid() = email.isValid() && password.isValid()
    }
}

/**
 * Creates a copy of the authentication UI state with updated properties.
 *
 * @param email Updated email input field state.
 * @param password Updated password input field state.
 * @param isLoading Updated authentication loading status.
 * @param isGoogleLoading Updated Google authentication loading status.
 * @param authState Updated authentication status.
 * @param errorMessage Updated error message.
 * @return A new UI state with the specified properties.
 */
fun AuthUiState.copy(
    email: TextField = this.email,
    password: TextField = this.password,
    isLoading: Boolean = this.isLoading,
    isGoogleLoading: Boolean = this.isGoogleLoading,
    authState: UserAuthState = this.authState,
    errorMessage: UiText? = this.errorMessage,
): AuthUiState = when (this) {
    is AuthUiState.Login -> copy(
        email = email,
        password = password,
        isLoading = isLoading,
        isGoogleLoading = isGoogleLoading,
        authState = authState,
        errorMessage = errorMessage,
    )

    is AuthUiState.Register -> copy(
        email = email,
        password = password,
        isLoading = isLoading,
        isGoogleLoading = isGoogleLoading,
        authState = authState,
        errorMessage = errorMessage,
    )
}