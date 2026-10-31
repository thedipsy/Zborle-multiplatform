package mk.ukim.finki.zborle.auth.presentation.composables

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import mk.ukim.finki.zborle.core.presentation.ZborleTheme
import org.jetbrains.compose.resources.stringResource
import zborle.shared.generated.resources.Res
import zborle.shared.generated.resources.button_tooltip
import zborle.shared.generated.resources.login
import zborle.shared.generated.resources.register

/**
 * Displays the primary sign-in or registration action.
 */
@Composable
internal fun AuthSubmitButton(
    isRegistering: Boolean,
    isLoading: Boolean,
    isEnabled: Boolean,
    onClick: () -> Unit,
) {
    val contentDescription = stringResource(Res.string.button_tooltip)
    Button(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth().semantics {
            this.role = Role.Button
            this.contentDescription = contentDescription
        },
        enabled = !isLoading && isEnabled,
    ) {
        if (isLoading) {
            CircularProgressIndicator(
                modifier = Modifier.size(20.dp),
                strokeWidth = 2.dp,
            )
        } else {
            val text = if (isRegistering) {
                Res.string.register
            } else {
                Res.string.login
            }
            Text(text = stringResource(text))
        }
    }
}

@Preview
@Composable
fun AuthSubmitButtonLoginPreview() =
    ZborleTheme {
        Surface {
            AuthSubmitButton(
                isRegistering = false,
                isLoading = false,
                isEnabled = true,
                onClick = {}
            )
        }
    }

@Preview
@Composable
fun AuthSubmitButtonLoginLoadingPreview() =
    ZborleTheme {
        Surface {
            AuthSubmitButton(
                isRegistering = false,
                isLoading = true,
                isEnabled = false,
                onClick = {}
            )
        }
    }

@Preview
@Composable
fun AuthSubmitButtonLoginDisabledPreview() =
    ZborleTheme {
        Surface {
            AuthSubmitButton(
                isRegistering = false,
                isLoading = false,
                isEnabled = true,
                onClick = {}
            )
        }
    }

@Preview
@Composable
fun AuthSubmitButtonRegisterPreview() =
    ZborleTheme {
        Surface {
            AuthSubmitButton(
                isRegistering = true,
                isLoading = false,
                isEnabled = true,
                onClick = {}
            )
        }
    }

@Preview
@Composable
fun AuthSubmitButtonRegisterLoadingPreview() =
    ZborleTheme {
        Surface {
            AuthSubmitButton(
                isRegistering = true,
                isLoading = true,
                isEnabled = true,
                onClick = {}
            )
        }
    }

@Preview
@Composable
fun AuthSubmitButtonRegisterDisabledPreview() =
    ZborleTheme {
        Surface {
            AuthSubmitButton(
                isRegistering = true,
                isLoading = false,
                isEnabled = false,
                onClick = {}
            )
        }
    }