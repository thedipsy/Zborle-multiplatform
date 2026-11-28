package mk.ukim.finki.zborle.auth.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.distinctUntilChangedBy
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import mk.ukim.finki.zborle.auth.domain.ObserveAuthStateUseCase
import mk.ukim.finki.zborle.auth.domain.RegisterWithEmailUseCase
import mk.ukim.finki.zborle.auth.domain.ResetEmailPasswordUseCase
import mk.ukim.finki.zborle.auth.domain.SendEmailVerificationUseCase
import mk.ukim.finki.zborle.auth.domain.SignInWithEmailUseCase
import mk.ukim.finki.zborle.auth.domain.SignInWithGoogleUseCase
import mk.ukim.finki.zborle.auth.domain.SignOutUseCase
import mk.ukim.finki.zborle.auth.domain.VerifyEmailUseCase
import mk.ukim.finki.zborle.auth.domain.models.AuthUser
import mk.ukim.finki.zborle.auth.presentation.uiState.AuthUiState
import mk.ukim.finki.zborle.auth.presentation.uiState.UserAuthState
import mk.ukim.finki.zborle.auth.presentation.uiState.copy
import mk.ukim.finki.zborle.core.domain.models.Outcome
import mk.ukim.finki.zborle.core.presentation.UiText
import mk.ukim.finki.zborle.notifications.domain.RegisterDeviceUseCase
import mk.ukim.finki.zborle.notifications.domain.UnregisterDeviceUseCase
import mk.ukim.finki.zborle.user.domain.CreateUserUseCase
import org.jetbrains.compose.resources.StringResource
import zborle.shared.generated.resources.Res
import zborle.shared.generated.resources.email_error
import zborle.shared.generated.resources.email_invalid_error
import zborle.shared.generated.resources.error_message
import zborle.shared.generated.resources.password_mistmatch

/**
 * View Model for authentication.
 *
 * @param signInWithEmail Authenticates a USER with email and password.
 * @param registerWithEmail Registers a new USER with email and password.
 * @param signOut Signs out the currently authenticated USER.
 * @param observeAuthState Observes changes to the current authentication state.
 * @param resetEmailPassword Sends a password reset email.
 * @param signInWithGoogle Authenticates a USER using Google credentials.
 * @param sendEmailVerification Sends a verification email to the current USER.
 * @param verifyEmail Refreshes the current USER's email verification status.
 */
class AuthViewModel(
    private val signInWithEmail: SignInWithEmailUseCase,
    private val registerWithEmail: RegisterWithEmailUseCase,
    private val signOut: SignOutUseCase,
    private val observeAuthState: ObserveAuthStateUseCase,
    private val resetEmailPassword: ResetEmailPasswordUseCase,
    private val signInWithGoogle: SignInWithGoogleUseCase,
    private val sendEmailVerification: SendEmailVerificationUseCase,
    private val verifyEmail: VerifyEmailUseCase,
    private val createUser: CreateUserUseCase,
    private val registerDeviceUseCase: RegisterDeviceUseCase,
    private val unregisterDeviceUseCase: UnregisterDeviceUseCase,
) : ViewModel() {

    private val _uiState =
        MutableStateFlow<AuthUiState>(AuthUiState.Login(authState = UserAuthState.Loading))
    val uiState = _uiState.asStateFlow()

    private val _showToastMessage = Channel<Unit>(Channel.BUFFERED)
    val showToastMessage = _showToastMessage.receiveAsFlow()

    // keeps track whether the user is freshly logging in or restoring session
    private var isNewLogin: Boolean = false

    init {
        observeAuthentication()
    }

    /**
     * Updates the email field and clears its validation error.
     *
     * @param email New email input.
     */
    fun onEmailTextChanged(email: String) {
        _uiState.update { state ->
            state.copy(
                email = state.email.copy(
                    text = email,
                    inlineErrorMessage = null,
                ),
                errorMessage = null,
            )
        }
    }

    /**
     * Validates the email when its input loses focus.
     *
     * @param focused Whether the email field is focused.
     */
    fun onEmailFocusChanged(focused: Boolean) {
        if (focused) return

        val email = uiState.value.email.text.trim()
        validateEmail(email = email, allowBlank = true)
    }

    /**
     * Updates the password field and clears its validation error.
     *
     * @param password New password input.
     */
    fun onPasswordTextChanged(password: String) {
        _uiState.update { state ->
            state.copy(
                password = state.password.copy(
                    text = password,
                    inlineErrorMessage = null,
                ),
                errorMessage = null,
            )
        }
    }

    /**
     * Validates password confirmation when the password field
     * loses focus during registration.
     *
     * @param focused Whether the password field is focused.
     */
    fun onPasswordFocusChanged(focused: Boolean) {
        if (!focused) {
            (uiState.value as? AuthUiState.Register)
                ?.let(::checkIfPasswordsMatch)
        }
    }

    /**
     * Updates the registration confirmation password.
     *
     * @param password New confirmation password input.
     */
    fun onConfirmPasswordTextChanged(password: String) {
        _uiState.update { state ->
            if (state !is AuthUiState.Register) return@update state

            state.copy(
                confirmPassword = state.confirmPassword.copy(
                    text = password,
                    inlineErrorMessage = null,
                ),
                errorMessage = null,
            )
        }
    }

    /**
     * Switches between login and registration screens.
     */
    fun onAuthModeToggle() {
        _uiState.update { state ->
            when (state) {
                is AuthUiState.Login -> AuthUiState.Register(authState = state.authState)
                is AuthUiState.Register -> AuthUiState.Login(authState = state.authState)
            }
        }
    }

    /**
     * Sends a password reset email to the entered address.
     *
     * Validates the email before requesting a reset.
     */
    fun onForgotPasswordClicked() {
        val uiState = uiState.value as? AuthUiState.Login ?: return
        _uiState.update { it.copy(errorMessage = null) }
        val email = uiState.email.text.trim()
        if (!validateEmail(email)) return

        viewModelScope.launch {
            when (val result = resetEmailPassword.invoke(email = email)) {
                is Outcome.Success -> {
                    _showToastMessage.trySend(Unit)
                }

                is Outcome.Failure -> setError(error = result.error.errorMessage)
            }
        }
    }

    /**
     * Marks the start of the external Google sign-in flow.
     */
    fun onGoogleSignInStarted() {
        _uiState.update {
            it.copy(isGoogleLoading = true, errorMessage = null)
        }
    }

    /**
     * Clears Google sign-in loading after cancellation.
     */
    fun onGoogleSignInCancelled() {
        _uiState.update {
            it.copy(isGoogleLoading = false, errorMessage = null)
        }
    }

    /**
     * Displays an error from the external Google sign-in flow.
     */
    fun onGoogleSignInError() {
        setError(Res.string.error_message)
    }

    /**
     * Authenticates a USER with Google credentials.
     *
     * @param idToken Google ID token.
     * @param accessToken Optional Google access token.
     */
    fun onGoogleSignIn(
        idToken: String,
        accessToken: String? = null,
    ) {
        _uiState.update { it.copy(isGoogleLoading = true) }
        viewModelScope.launch {
            val result = signInWithGoogle.invoke(idToken = idToken, accessToken = accessToken)
            when (result) {
                is Outcome.Success -> {
                    _uiState.update { it.copy(isGoogleLoading = false) }
                }

                is Outcome.Failure -> setError(error = result.error.errorMessage)
            }
        }
    }

    /**
     * Signs out the currently authenticated USER.
     */
    fun signOut() {
        viewModelScope.launch {
            unregisterDeviceUseCase.invoke() // ignore result
            signOut.invoke() // ignore result
        }
    }

    /**
     * Refreshes the current USER's email verification status.
     */
    fun verifyEmail() {
        _uiState.update { it.copy(isLoading = true) }
        viewModelScope.launch {
            when (val result = verifyEmail.invoke()) {
                is Outcome.Success -> {
                    _uiState.update { it.copy(isLoading = false) }
                }

                is Outcome.Failure -> setError(error = result.error.errorMessage)

            }
        }
    }

    /**
     * Sends an email verification message to the current USER.
     */
    fun sendEmailVerification() {
        _uiState.update { it.copy(isLoading = true) }
        viewModelScope.launch {
            when (val result = sendEmailVerification.invoke()) {
                is Outcome.Success -> {
                    _uiState.update { it.copy(isLoading = false) }
                }

                is Outcome.Failure -> setError(error = result.error.errorMessage)
            }
        }
    }

    /**
     * Validates and submits the current authentication form.
     */
    fun onSubmitClicked() {
        val state = uiState.value
        if (state.isLoading || state.isGoogleLoading) return

        val email = state.email.text.trim()
        val password = state.password.text

        if (!validateEmail(email)) return
        if (state is AuthUiState.Register && !checkIfPasswordsMatch(state)) return

        _uiState.update { it.copy(isLoading = true) }
        viewModelScope.launch {
            val result = when (state) {
                is AuthUiState.Register ->
                    registerWithEmail(email = email, password = password)

                is AuthUiState.Login ->
                    signInWithEmail(email = email, password = password)
            }
            when (result) {
                is Outcome.Success -> Unit /* ignore result */

                is Outcome.Failure -> setError(error = result.error.errorMessage)
            }
        }
    }

    private fun validateEmail(email: String, allowBlank: Boolean = false): Boolean {
        val error = when {
            allowBlank && email.isBlank() -> null
            !allowBlank && email.isBlank() -> Res.string.email_error
            !EMAIL_REGEX.matches(email) -> Res.string.email_invalid_error
            else -> null
        }

        error?.let(::setEmailError)
        return error == null
    }

    private fun setEmailError(error: StringResource) {
        _uiState.update { state ->
            state.copy(
                email = state.email.copy(
                    inlineErrorMessage = error,
                )
            )
        }
    }

    private fun checkIfPasswordsMatch(
        state: AuthUiState.Register
    ): Boolean {
        val password = state.password.text
        val confirmation = state.confirmPassword.text

        val mismatch = password.isNotBlank() &&
                confirmation.isNotBlank() &&
                password != confirmation

        _uiState.update { current ->
            if (current !is AuthUiState.Register) return@update current

            current.copy(
                confirmPassword = current.confirmPassword.copy(
                    inlineErrorMessage = if (mismatch) {
                        Res.string.password_mistmatch
                    } else {
                        null
                    }
                )
            )
        }

        return !mismatch
    }

    private fun observeAuthentication() {
        viewModelScope.launch {
            observeAuthState()
                .distinctUntilChangedBy { user ->
                    user?.uid to user?.isEmailVerified
                }
                .collect { user ->
                    if (user == null) {
                        isNewLogin = true
                        _uiState.update { state ->
                            state.copy(
                                authState = UserAuthState.Unauthenticated,
                                isLoading = false,
                                isGoogleLoading = false,
                            )
                        }
                    } else {
                        onSuccess(user)
                        _uiState.value = AuthUiState.Login(
                            authState = UserAuthState.Authenticated(
                                userId = user.uid,
                                email = user.email,
                                isVerified = user.isEmailVerified,
                            )
                        )
                    }
                }
        }
    }

    private fun setError(error: StringResource) {
        _uiState.update {
            it.copy(
                errorMessage = UiText.StringResourceId(error),
                isLoading = false,
                isGoogleLoading = false,
            )
        }
    }

    private suspend fun onSuccess(user: AuthUser) {
        if (user.isEmailVerified) {
            if (isNewLogin) {
                createUser(user)
                isNewLogin = false
            }
            registerDevice()
        }
    }

    private fun registerDevice() {
        viewModelScope.launch {
            registerDeviceUseCase()
        }
    }

    private companion object {
        val EMAIL_REGEX = Regex("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")
    }
}
