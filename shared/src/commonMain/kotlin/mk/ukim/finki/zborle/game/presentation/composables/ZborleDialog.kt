package mk.ukim.finki.zborle.game.presentation.composables

import androidx.compose.runtime.Composable
import mk.ukim.finki.zborle.game.presentation.composables.dialogs.AlreadyGuessedDialog
import mk.ukim.finki.zborle.game.presentation.composables.dialogs.CongratulationsDialog
import mk.ukim.finki.zborle.game.presentation.composables.dialogs.GameOverDialog
import mk.ukim.finki.zborle.game.presentation.composables.dialogs.HowToPlayDialog
import mk.ukim.finki.zborle.game.presentation.composables.dialogs.ProfileDialog
import mk.ukim.finki.zborle.game.presentation.composables.dialogs.StatisticsDialog
import mk.ukim.finki.zborle.game.presentation.uistate.DialogState

/**
 * Displays the dialog corresponding to the given [DialogState].
 *
 * @param dialog the state determining which dialog to display.
 * @param onDismissRequest callback invoked when the dialog requests dismissal.
 */
@Composable
fun ZborleDialog(
    dialog: DialogState,
    onDismissRequest: () -> Unit,
    onSignOut: (() -> Unit)? = null,
) = when (dialog) {
    DialogState.AlreadyGuessed -> AlreadyGuessedDialog(onDismissRequest)
    DialogState.Congratulations -> CongratulationsDialog(onDismissRequest)
    DialogState.GameOver -> GameOverDialog(onDismissRequest)
    is DialogState.HowToPlay -> HowToPlayDialog(dialog.guessExamples, onDismissRequest)
    is DialogState.StatisticsDialogState -> StatisticsDialog(dialog, onDismissRequest)
    is DialogState.Profile -> ProfileDialog(dialog, onDismissRequest, onSignOut)
}