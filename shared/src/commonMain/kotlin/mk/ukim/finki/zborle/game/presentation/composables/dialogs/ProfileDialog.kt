package mk.ukim.finki.zborle.game.presentation.composables.dialogs

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AccountCircle
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import mk.ukim.finki.zborle.core.presentation.ZborleTheme
import mk.ukim.finki.zborle.core.presentation.composables.Dialog
import mk.ukim.finki.zborle.core.presentation.composables.LogoutButton
import mk.ukim.finki.zborle.core.presentation.utils.parseBold
import mk.ukim.finki.zborle.game.presentation.uistate.DialogState
import org.jetbrains.compose.resources.StringResource
import org.jetbrains.compose.resources.stringResource
import zborle.shared.generated.resources.Res
import zborle.shared.generated.resources.email_details
import zborle.shared.generated.resources.name_details
import zborle.shared.generated.resources.profile
import zborle.shared.generated.resources.unknown

/**
 * Displays a dialog containing user details.
 *
 * @param dialog The state of the profile dialog.
 * @param onDismissRequest callback invoked when the dialog is dismissed.
 */
@Composable
fun ProfileDialog(
    dialog: DialogState.Profile,
    onDismissRequest: () -> Unit,
    onSignOut: (() -> Unit)?,
) = Dialog(
    title = Res.string.profile,
    onDismissRequest = { onDismissRequest() },
) {
    Icon(
        modifier = Modifier.size(64.dp),
        imageVector = Icons.Outlined.AccountCircle,
        contentDescription = null,
        tint = ZborleTheme.iconColors.default,
    )
    Spacer(modifier = Modifier.size(8.dp))

    UserDetails(label = Res.string.name_details, text = dialog.name)
    UserDetails(label = Res.string.email_details, text = dialog.email)

    onSignOut?.let {
        LogoutButton(
            onSignOut = onSignOut,
            modifier = Modifier.padding(vertical = 16.dp),
        )
    }
}

@Composable
private fun UserDetails(label: StringResource, text: String?) =
    Column(
        modifier = Modifier.padding(vertical = 4.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            text = stringResource(label).parseBold(),
            color = ZborleTheme.textColors.default,
        )
        if (text != null) {
            Text(
                text = text,
                color = ZborleTheme.textColors.default,
            )
        } else {
            Text(
                text = stringResource(Res.string.unknown),
                color = ZborleTheme.textColors.default,
            )
        }
    }
