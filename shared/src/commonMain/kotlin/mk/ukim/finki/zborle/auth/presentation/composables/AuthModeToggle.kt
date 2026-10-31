package mk.ukim.finki.zborle.auth.presentation.composables


import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import mk.ukim.finki.zborle.core.presentation.ZborleTheme
import mk.ukim.finki.zborle.core.presentation.utils.parseBold
import org.jetbrains.compose.resources.stringResource
import zborle.shared.generated.resources.Res
import zborle.shared.generated.resources.hasAccountThenLogin
import zborle.shared.generated.resources.noAccountThenRegister

/**
 * Displays an action for switching between sign-in and registration.
 */
@Composable
fun AuthModeToggle(
    isRegistering: Boolean,
    onToggle: () -> Unit,
) = TextButton(onClick = onToggle) {
    Text(
        text = if (isRegistering) {
            stringResource(Res.string.hasAccountThenLogin)
        } else {
            stringResource(Res.string.noAccountThenRegister)
        }.parseBold(),
        textDecoration = TextDecoration.Underline,
    )
}


@Preview
@Composable
fun AuthModeToggleLoginPreview() =
    ZborleTheme {
        Surface {
            AuthModeToggle(
                isRegistering = false,
                onToggle = {},
            )
        }
    }

@Preview
@Composable
fun AuthModeToggleRegisterPreview() =
    ZborleTheme {
        Surface {
            AuthModeToggle(
                isRegistering = true,
                onToggle = {},
            )
        }
    }
