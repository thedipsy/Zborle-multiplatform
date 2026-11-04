package mk.ukim.finki.zborle.core.presentation.composables

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.Logout
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import mk.ukim.finki.zborle.core.presentation.ZborleTheme
import org.jetbrains.compose.resources.stringResource
import zborle.shared.generated.resources.Res
import zborle.shared.generated.resources.logout

/**
 * Displays a logout button with an icon.
 *
 * @param onSignOut Called when the logout button is clicked.
 * @param modifier Modifier applied to the button.
 */
@Composable
fun LogoutButton(
    onSignOut: () -> Unit,
    modifier: Modifier = Modifier,
) = TextButton(
    modifier = modifier,
    onClick = onSignOut,
    colors = ButtonDefaults.textButtonColors(contentColor = ZborleTheme.iconColors.red),
) {
    Text(
        text = stringResource(Res.string.logout),
        fontSize = 16.sp
    )
    Spacer(Modifier.width(8.dp))

    Icon(
        imageVector = Icons.AutoMirrored.Outlined.Logout,
        tint = ZborleTheme.iconColors.red,
        contentDescription = null,
        modifier = Modifier.size(24.dp)
    )
}
