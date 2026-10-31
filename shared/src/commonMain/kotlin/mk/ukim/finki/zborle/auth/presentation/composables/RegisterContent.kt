package mk.ukim.finki.zborle.auth.presentation.composables

import androidx.compose.runtime.Composable
import mk.ukim.finki.zborle.auth.presentation.uiState.AuthUiState

/**
 * Displays the registration form and available authentication actions.
 *
 * @param uiState Current registration UI state.
 * @param onEmailTextChanged Called when the email text changes.
 * @param onEmailFocusChanged Called when the email field gains or loses focus.
 * @param onPasswordTextChanged Called when the password text changes.
 * @param onPasswordFocusChanged Called when the password field gains or loses focus.
 * @param onConfirmPasswordChanged Called when the confirmation password changes.
 * @param onSubmitClicked Called when the registration button is clicked.
 * @param onAuthModeToggle Called when switching to login.
 * @param onGoogleSignIn Called when Google sign-in is requested.
 */
@Composable
fun RegisterContent(
    uiState: AuthUiState.Register,
    onEmailTextChanged: (String) -> Unit,
    onEmailFocusChanged: (Boolean) -> Unit,
    onPasswordTextChanged: (String) -> Unit,
    onPasswordFocusChanged: (Boolean) -> Unit,
    onConfirmPasswordChanged: (String) -> Unit,
    onSubmitClicked: () -> Unit,
    onAuthModeToggle: () -> Unit,
    onGoogleSignIn: () -> Unit,
) {
    RegisterForm(
        email = uiState.email,
        password = uiState.password,
        confirmPassword = uiState.confirmPassword,
        errorMessage = uiState.errorMessage,
        onEmailTextChanged = onEmailTextChanged,
        onEmailFocusChanged = onEmailFocusChanged,
        onPasswordTextChanged = onPasswordTextChanged,
        onPasswordFocusChanged = onPasswordFocusChanged,
        onConfirmPasswordChange = onConfirmPasswordChanged,
    )

    AuthSubmitButton(
        isRegistering = true,
        isLoading = uiState.isLoading,
        isEnabled = uiState.isInputValid(),
        onClick = onSubmitClicked,
    )

    AuthDivider()

    GoogleSignInButton(
        isLoading = uiState.isGoogleLoading,
        onClick = onGoogleSignIn,
    )

    AuthModeToggle(
        isRegistering = true,
        onToggle = onAuthModeToggle,
    )
}