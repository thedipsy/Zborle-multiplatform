package mk.ukim.finki.zborle.game.presentation.composables.dialogs

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import mk.ukim.finki.zborle.core.presentation.ZborleTheme
import mk.ukim.finki.zborle.core.presentation.composables.Dialog
import mk.ukim.finki.zborle.core.presentation.composables.LogoutButton
import mk.ukim.finki.zborle.core.presentation.composables.ZborleTile
import mk.ukim.finki.zborle.game.domain.models.LetterStatus
import mk.ukim.finki.zborle.game.presentation.uistate.DialogState
import org.jetbrains.compose.resources.stringResource
import zborle.shared.generated.resources.Res
import zborle.shared.generated.resources.profile
import zborle.shared.generated.resources.username

/**
 * Displays the USER's profile information and an optional sign-out action.
 *
 * @param dialog State containing the USER's profile details.
 * @param onDismissRequest Callback invoked when the dialog is dismissed.
 * @param onSignOut Optional callback invoked when the USER signs out.
 */
@Composable
fun ProfileDialog(
    dialog: DialogState.Profile,
    onDismissRequest: () -> Unit,
    onSignOut: (() -> Unit)?,
) = Dialog(
    title = Res.string.profile,
    onDismissRequest = onDismissRequest,
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        val letterIcon = dialog.name?.first() ?: dialog.email?.first() ?: ' '

        Row(modifier = Modifier.padding(top = 32.dp, bottom = 12.dp).size(88.dp)) {
            ZborleTile(
                letter = letterIcon,
                letterStatus = LetterStatus.CORRECT,
                index = 0,
            )
        }

        val name = dialog.name?.takeIf { it.isNotBlank() } ?: stringResource(Res.string.username)
        Text(
            text = name,
            color = ZborleTheme.textColors.default,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
            fontSize = 18.sp,
        )

        dialog.email?.takeIf { it.isNotBlank() }?.let { email ->
            Text(
                text = email,
                color = ZborleTheme.textColors.default,
                textAlign = TextAlign.Center,
                fontSize = 14.sp,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
        }

        onSignOut?.let {
            Spacer(modifier = Modifier.size(8.dp))

            LogoutButton(
                onSignOut = it,
                modifier = Modifier.padding(top = 12.dp),
            )
        }
    }
}