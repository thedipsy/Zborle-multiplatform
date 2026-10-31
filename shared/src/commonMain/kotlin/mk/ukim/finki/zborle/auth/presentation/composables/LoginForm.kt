package mk.ukim.finki.zborle.auth.presentation.composables

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import mk.ukim.finki.zborle.auth.presentation.uiState.TextField
import mk.ukim.finki.zborle.core.presentation.UiText
import zborle.shared.generated.resources.Res
import zborle.shared.generated.resources.password

/**
 * Displays the email and password fields with validation and authentication errors.
 *
 * @param email Current email input and validation state.
 * @param password Current password input and validation state.
 * @param errorMessage Optional authentication error message.
 * @param onEmailTextChanged Called when the email text changes.
 * @param onEmailFocusChanged Called when the email field gains or loses focus.
 * @param onPasswordTextChanged Called when the password text changes.
 * @param onPasswordFocusChanged Called when the password field gains or loses focus.
 */
@Composable
fun LoginForm(
    email: TextField,
    password: TextField,
    errorMessage: UiText?,
    onEmailTextChanged: (String) -> Unit,
    onEmailFocusChanged: (Boolean) -> Unit,
    onPasswordTextChanged: (String) -> Unit,
    onPasswordFocusChanged: (Boolean) -> Unit,
) = Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
    AuthEmailTextField(
        textField = email,
        onTextChanged = onEmailTextChanged,
        onFocusChanged = onEmailFocusChanged,
    )

    AuthPasswordTextField(
        textField = password,
        onTextChanged = onPasswordTextChanged,
        labelId = Res.string.password,
        onFocusChanged = onPasswordFocusChanged,
    )

    errorMessage?.let {
        Text(
            text = errorMessage.asString(),
            color = MaterialTheme.colorScheme.error,
            style = MaterialTheme.typography.bodyMedium,
        )
    }
}
