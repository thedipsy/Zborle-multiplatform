package mk.ukim.finki.zborle.game.presentation.composables.dialogs

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import mk.ukim.finki.zborle.core.presentation.ZborleTheme
import mk.ukim.finki.zborle.core.presentation.composables.Dialog
import org.jetbrains.compose.resources.stringResource
import zborle.shared.generated.resources.Res
import zborle.shared.generated.resources.come_back_tomorrow
import zborle.shared.generated.resources.did_not_guess_the_word
import zborle.shared.generated.resources.game_over

/**
 * Displays a dialog informing the USER that the game is over.
 *
 * @param onDismissRequest callback invoked when the dialog is dismissed.
 */
@Composable
fun GameOverDialog(onDismissRequest: () -> Unit) =
    Dialog(
        title = Res.string.game_over,
        onDismissRequest = onDismissRequest
    ) {
        Text(
            text = stringResource(Res.string.did_not_guess_the_word),
            color = ZborleTheme.textColors.error,
            fontWeight = FontWeight.Bold,
            fontSize = 22.sp,
            textAlign = TextAlign.Center,
        )
        Spacer(modifier = Modifier.height(24.dp))
        Text(
            modifier = Modifier.padding(bottom = 6.dp),
            text = stringResource(Res.string.come_back_tomorrow),
            color = ZborleTheme.textColors.default,
            fontSize = 14.sp,
            textAlign = TextAlign.Center,
        )
    }