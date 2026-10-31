package mk.ukim.finki.zborle.auth.presentation.composables

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import mk.ukim.finki.zborle.core.presentation.ZborleTheme
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import zborle.shared.generated.resources.Res
import zborle.shared.generated.resources.continueWithGoogle
import zborle.shared.generated.resources.google_logo

/**
 * Displays a Google sign-in button.
 *
 * @param isLoading Whether the sign-in process is in progress.
 * @param onClick Called when the button is clicked.
 */
@Composable
internal fun GoogleSignInButton(
    isLoading: Boolean,
    onClick: () -> Unit,
) = OutlinedButton(
    modifier = Modifier
        .height(44.dp)
        .fillMaxWidth(),
    onClick = onClick,
    enabled = !isLoading,
    contentPadding = PaddingValues(horizontal = 16.dp)
) {
    if (isLoading) {
        CircularProgressIndicator(
            modifier = Modifier.size(20.dp),
            strokeWidth = 2.dp,
        )
    } else {
        Icon(
            painter = painterResource(Res.drawable.google_logo),
            contentDescription = null,
            modifier = Modifier.size(20.dp),
            tint = Color.Unspecified
        )

        Spacer(Modifier.width(12.dp))

        Text(
            text = stringResource(Res.string.continueWithGoogle),
            fontSize = 14.sp
        )
    }
}

@Preview
@Composable
fun GoogleSignInButtonPreview() =
    ZborleTheme {
        Surface {
            GoogleSignInButton(
                isLoading = false,
                onClick = {},
            )
        }
    }