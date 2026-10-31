package mk.ukim.finki.zborle.game.presentation.composables.dialogs

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color.Companion.Black
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import mk.ukim.finki.zborle.core.presentation.composables.Dialog
import org.jetbrains.compose.resources.stringResource
import zborle.shared.generated.resources.Res
import zborle.shared.generated.resources.come_back_tomorrow
import zborle.shared.generated.resources.congratulations

/**
 * Displays a dialog after the user successfully guesses the word.
 *
 * @param onDismissRequest callback invoked when the dialog is dismissed.
 */
@Composable
fun CongratulationsDialog(onDismissRequest: () -> Unit) =
    Dialog(
        title = Res.string.congratulations,
        onDismissRequest = onDismissRequest
    ) {
        Text(
            modifier = Modifier.padding(bottom = 6.dp),
            text = stringResource(Res.string.come_back_tomorrow),
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp,
            textAlign = TextAlign.Center,
            color = Black
        )
    }