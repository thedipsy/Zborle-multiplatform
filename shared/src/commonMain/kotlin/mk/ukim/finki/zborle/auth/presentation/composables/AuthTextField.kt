package mk.ukim.finki.zborle.auth.presentation.composables

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material.icons.outlined.VisibilityOff
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import mk.ukim.finki.zborle.auth.presentation.uiState.TextField
import mk.ukim.finki.zborle.core.presentation.ZborleTheme
import org.jetbrains.compose.resources.StringResource
import org.jetbrains.compose.resources.stringResource
import zborle.shared.generated.resources.Res
import zborle.shared.generated.resources.email
import zborle.shared.generated.resources.password

/**
 * Displays an email input field with validation feedback.
 *
 * @param textField Current text and validation state.
 * @param onTextChanged Called when the email text changes.
 * @param onFocusChanged Called when the field gains or loses focus.
 */
@Composable
fun AuthEmailTextField(
    textField: TextField,
    onTextChanged: (String) -> Unit,
    onFocusChanged: (Boolean) -> Unit,
) = OutlinedTextField(
    modifier = Modifier
        .fillMaxWidth()
        .onFocusChanged { focusState ->
            onFocusChanged(focusState.isFocused)
        },
    value = textField.text,
    onValueChange = onTextChanged,
    label = { Text(stringResource(Res.string.email)) },
    leadingIcon = { Icon(imageVector = Icons.Outlined.Email, contentDescription = null) },
    shape = RoundedCornerShape(12.dp),
    singleLine = true,
    enabled = true,
    supportingText = getErrorText(textField.inlineErrorMessage)
)

/**
 * Displays a password input field with visibility toggle and validation feedback.
 *
 * @param textField Current text and validation state.
 * @param labelId String resource used as the field label.
 * @param onTextChanged Called when the password text changes.
 * @param onFocusChanged Called when the field's focus changes.
 * @param keyboardOptions Keyboard configuration for the input field.
 */
@Composable
fun AuthPasswordTextField(
    textField: TextField,
    labelId: StringResource,
    onTextChanged: (String) -> Unit,
    onFocusChanged: (Boolean) -> Unit,
    keyboardOptions: KeyboardOptions =
        KeyboardOptions(keyboardType = KeyboardType.Password, imeAction = ImeAction.Done),
) {
    var passwordVisibilityIcon by remember { mutableStateOf(Icons.Outlined.VisibilityOff) }
    var passwordVisualTransformation: VisualTransformation by remember {
        mutableStateOf(PasswordVisualTransformation())
    }

    OutlinedTextField(
        modifier = Modifier
            .fillMaxWidth()
            .onFocusChanged { focusState ->
                onFocusChanged(focusState.isFocused)
            },
        value = textField.text,
        onValueChange = onTextChanged,
        label = { Text(stringResource(labelId)) },
        leadingIcon = { Icon(Icons.Outlined.Lock, contentDescription = null) },
        trailingIcon = {
            Icon(
                modifier = Modifier.clickable {
                    if (passwordVisualTransformation is PasswordVisualTransformation) {
                        passwordVisualTransformation = VisualTransformation.None
                        passwordVisibilityIcon = Icons.Outlined.Visibility
                    } else {
                        passwordVisualTransformation = PasswordVisualTransformation()
                        passwordVisibilityIcon = Icons.Outlined.VisibilityOff
                    }
                },
                imageVector = passwordVisibilityIcon,
                contentDescription = null,
            )
        },
        singleLine = true,
        shape = RoundedCornerShape(12.dp),
        visualTransformation = passwordVisualTransformation,
        enabled = true,
        supportingText = getErrorText(textField.inlineErrorMessage),
        keyboardOptions = keyboardOptions,
    )
}

private fun getErrorText(errorMessage: StringResource?): (@Composable () -> Unit)? =
    if (errorMessage != null) {
        {
            Text(
                modifier = Modifier.fillMaxWidth(),
                text = stringResource(errorMessage),
                color = MaterialTheme.colorScheme.error
            )
        }
    } else {
        null
    }


@Preview
@Composable
fun AuthEmailTextFieldPreview() =
    ZborleTheme {
        Surface {
            AuthEmailTextField(
                textField = TextField(""),
                onTextChanged = {},
                onFocusChanged = {},
            )
        }
    }

@Preview
@Composable
fun AuthPasswordTextFieldPreview() =
    ZborleTheme {
        Surface {
            AuthPasswordTextField(
                textField = TextField(""),
                labelId = Res.string.password,
                onTextChanged = {},
                onFocusChanged = {},
            )
        }
    }
