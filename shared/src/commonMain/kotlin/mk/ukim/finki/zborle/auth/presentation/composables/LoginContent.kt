package mk.ukim.finki.zborle.auth.presentation.composables

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import mk.ukim.finki.zborle.auth.presentation.uiState.AuthUiState
import mk.ukim.finki.zborle.core.presentation.ZborleTheme
import org.jetbrains.compose.resources.stringResource
import zborle.shared.generated.resources.Res
import zborle.shared.generated.resources.forgotten_password

/**
 * Displays the login form and available authentication actions.
 *
 * @param uiState Current login UI state.
 * @param onEmailTextChanged Called when the email text changes.
 * @param onEmailFocusChanged Called when the email field gains or loses focus.
 * @param onPasswordTextChanged Called when the password text changes.
 * @param onPasswordFocusChanged Called when the password field gains or loses focus.
 * @param onGoogleSignIn Called when Google sign-in is requested.
 * @param onSubmitClicked Called when the login button is clicked.
 * @param onAuthModeToggle Called when switching to registration.
 * @param onForgotPasswordClicked Called when password recovery is requested.
 */
@Composable
fun LoginContent(
    uiState: AuthUiState.Login,
    onEmailTextChanged: (String) -> Unit,
    onEmailFocusChanged: (Boolean) -> Unit,
    onPasswordTextChanged: (String) -> Unit,
    onPasswordFocusChanged: (Boolean) -> Unit,
    onGoogleSignIn: () -> Unit,
    onSubmitClicked: () -> Unit,
    onAuthModeToggle: () -> Unit,
    onForgotPasswordClicked: () -> Unit,
) {
    LoginForm(
        email = uiState.email,
        password = uiState.password,
        errorMessage = uiState.errorMessage,
        onEmailTextChanged = onEmailTextChanged,
        onEmailFocusChanged = onEmailFocusChanged,
        onPasswordTextChanged = onPasswordTextChanged,
        onPasswordFocusChanged = onPasswordFocusChanged,
    )

    AuthSubmitButton(
        isRegistering = false,
        isLoading = uiState.isLoading,
        isEnabled = uiState.isInputValid(),
        onClick = onSubmitClicked,
    )

    AuthDivider()

    GoogleSignInButton(
        isLoading = uiState.isGoogleLoading,
        onClick = onGoogleSignIn,
    )

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        AuthModeToggle(
            isRegistering = false,
            onToggle = onAuthModeToggle,
        )
        TextButton(onClick = onForgotPasswordClicked) {
            Text(
                text = stringResource(Res.string.forgotten_password),
                color = ZborleTheme.buttonColors.buttonText
            )
        }
    }
}
