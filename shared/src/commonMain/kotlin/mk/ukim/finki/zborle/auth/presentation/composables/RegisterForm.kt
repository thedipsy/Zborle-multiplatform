package mk.ukim.finki.zborle.auth.presentation.composables

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import mk.ukim.finki.zborle.auth.presentation.uiState.TextField
import mk.ukim.finki.zborle.core.presentation.UiText
import zborle.shared.generated.resources.Res
import zborle.shared.generated.resources.password
import zborle.shared.generated.resources.password_confirm

/**
 * Displays the email, password, and confirmation fields with validation and authentication errors.
 *
 * @param email Current email input and validation state.
 * @param password Current password input and validation state.
 * @param confirmPassword Current confirmation password input and validation state.
 * @param errorMessage Optional authentication error message.
 * @param onEmailTextChanged Called when the email text changes.
 * @param onEmailFocusChanged Called when the email field gains or loses focus.
 * @param onPasswordTextChanged Called when the password text changes.
 * @param onPasswordFocusChanged Called when a password field gains or loses focus.
 * @param onConfirmPasswordChange Called when the confirmation password changes.
 */
@Composable
fun RegisterForm(
    email: TextField,
    password: TextField,
    confirmPassword: TextField,
    errorMessage: UiText?,
    onEmailTextChanged: (String) -> Unit,
    onEmailFocusChanged: (Boolean) -> Unit,
    onPasswordTextChanged: (String) -> Unit,
    onPasswordFocusChanged: (Boolean) -> Unit,
    onConfirmPasswordChange: (String) -> Unit,
) = Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
    AuthEmailTextField(
        textField = email,
        onTextChanged = onEmailTextChanged,
        onFocusChanged = onEmailFocusChanged,
    )

    AuthPasswordTextField(
        textField = password,
        onTextChanged = onPasswordTextChanged,
        onFocusChanged = onPasswordFocusChanged,
        labelId = Res.string.password,
    )

    AuthPasswordTextField(
        textField = confirmPassword,
        onTextChanged = onConfirmPasswordChange,
        onFocusChanged = onPasswordFocusChanged,
        labelId = Res.string.password_confirm,
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Password,
            imeAction = ImeAction.Done,
        ),
    )
    errorMessage?.let {
        Text(
            text = errorMessage.asString(),
            color = MaterialTheme.colorScheme.error,
            style = MaterialTheme.typography.bodyMedium,
        )
    }
}
