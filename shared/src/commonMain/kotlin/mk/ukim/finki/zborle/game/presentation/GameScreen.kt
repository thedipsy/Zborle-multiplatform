package mk.ukim.finki.zborle.game.presentation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.LifecycleResumeEffect
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import mk.ukim.finki.zborle.core.presentation.composables.MacedonianKeyboard
import mk.ukim.finki.zborle.game.domain.models.GameStatus
import mk.ukim.finki.zborle.game.presentation.composables.ZborleBoard
import mk.ukim.finki.zborle.game.presentation.composables.ZborleDialog
import mk.ukim.finki.zborle.game.presentation.composables.ZborleToolbar
import mk.ukim.finki.zborle.game.presentation.composables.guessAttemptsPreview
import mk.ukim.finki.zborle.game.presentation.composables.letterInputStatePreview
import mk.ukim.finki.zborle.game.presentation.uistate.GameState
import org.koin.compose.viewmodel.koinViewModel
import org.koin.core.parameter.parametersOf

/**
 * Displays the game screen.
 *
 * @param userId The ID of the USER.
 * @param onSignOut Invoked when the USER signs out.
 */
@Composable
fun GameScreen(
    userId: String,
    onSignOut: () -> Unit,
) {
    val viewModel: GameViewModel = koinViewModel(
        parameters = { parametersOf(userId) }
    )
    LifecycleResumeEffect(viewModel) {
        viewModel.observeNewDay()
        onPauseOrDispose { viewModel.stopObservingNewDay() }
    }
    GameScreen(
        uiState = viewModel.uiState.collectAsStateWithLifecycle().value,
        onInputEntered = viewModel::onLetterInput,
        onInputRemoved = viewModel::onBackspaceClicked,
        onDialogDismiss = viewModel::onDismissDialog,
        onHowToPlayClicked = viewModel::onHowToPlayClicked,
        onEnterClicked = viewModel::onEnterClicked,
        onStatisticsClicked = {},
        onProfileShow = viewModel::onProfileShow,
        onSignOut = onSignOut,
    )
}

@Composable
fun GameScreen(
    uiState: GameState,
    onInputEntered: (String) -> Unit,
    onInputRemoved: () -> Unit,
    onDialogDismiss: () -> Unit,
    onEnterClicked: () -> Unit,
    onStatisticsClicked: () -> Unit,
    onHowToPlayClicked: () -> Unit,
    onProfileShow: () -> Unit,
    onSignOut: () -> Unit,
) {
    val snackBarHostState = remember { SnackbarHostState() }
    Scaffold(
        snackbarHost = {
            SnackbarHost(hostState = snackBarHostState)
        },
    ) {
        Box(
            modifier = Modifier.fillMaxSize()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .navigationBarsPadding()
                    .padding(vertical = 12.dp)
            ) {
                ZborleToolbar(
                    onHowToIconClick = onHowToPlayClicked,
                    onStatisticsIconClick = onStatisticsClicked,
                    onProfileShow = onProfileShow,
                )
                Spacer(modifier = Modifier.height(16.dp))
                ZborleBoard(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(2f),
                    guessAttempts = uiState.guessAttempts
                )
                Spacer(modifier = Modifier.height(16.dp))
                MacedonianKeyboard(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    letterInputState = uiState.letterInputState,
                    onEnterClicked = onEnterClicked,
                    onLetterEntered = onInputEntered,
                    onBackspaceClicked = onInputRemoved,
                )

            }

            uiState.dialog?.let { dialog ->
                ZborleDialog(
                    dialog = dialog,
                    onDismissRequest = onDialogDismiss,
                    onSignOut = onSignOut,
                )
            }
        }

        val errorMessage = uiState.errorMessage?.asString()

        LaunchedEffect(errorMessage) {
            if (errorMessage != null) {
                snackBarHostState.showSnackbar(errorMessage)
            }
        }
    }
}


@Preview
@Composable
fun GameScreenPreview() =
    Surface {
        GameScreen(
            uiState = GameState(
                guessAttempts = guessAttemptsPreview,
                gameStatus = GameStatus.IN_PROGRESS,
                letterInputState = letterInputStatePreview,
                dialog = null,
                errorMessage = null,
            ),
            onInputEntered = {},
            onInputRemoved = {},
            onDialogDismiss = {},
            onEnterClicked = {},
            onStatisticsClicked = {},
            onHowToPlayClicked = {},
            onSignOut = {},
            onProfileShow = {},
        )
    }
