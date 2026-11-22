package mk.ukim.finki.zborle.game.presentation.composables.dialogs

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color.Companion.Black
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import mk.ukim.finki.zborle.core.presentation.composables.Dialog
import mk.ukim.finki.zborle.game.presentation.uistate.DialogState
import org.jetbrains.compose.resources.StringResource
import org.jetbrains.compose.resources.stringResource
import zborle.shared.generated.resources.Res
import zborle.shared.generated.resources.overall_attempts_text
import zborle.shared.generated.resources.statistics
import zborle.shared.generated.resources.success_rate

/**
 * Displays a dialog with the USER's game statistics.
 *
 * @param dialog the state containing the statistics to display.
 * @param onDismissRequest callback invoked when the dialog is dismissed.
 */
@Composable
fun StatisticsDialog(
    dialog: DialogState.StatisticsDialogState,
    onDismissRequest: () -> Unit
) = Dialog(
    title = Res.string.statistics,
    onDismissRequest = onDismissRequest
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 12.dp, bottom = 32.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        PercentageInfo(dialog.gamesPlayed.orEmpty(), Res.string.overall_attempts_text)
        PercentageInfo(dialog.winPercentage.orEmpty(), Res.string.success_rate)
    }
}

@Composable
private fun RowScope.PercentageInfo(value: String, text: StringResource) =
    Column(
        modifier = Modifier.weight(1f),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            modifier = Modifier.padding(bottom = 6.dp),
            text = value,
            fontWeight = FontWeight.Bold,
            fontSize = 24.sp,
            textAlign = TextAlign.Center,
            color = Black
        )
        Text(
            text = stringResource(text),
            fontSize = 12.sp,
            textAlign = TextAlign.Center,
            color = Black,
            lineHeight = 14.sp
        )
    }