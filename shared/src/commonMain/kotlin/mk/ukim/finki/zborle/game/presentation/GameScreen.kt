package mk.ukim.finki.zborle.game.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import androidx.lifecycle.compose.LifecycleResumeEffect
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.emptyFlow
import kotlinx.coroutines.withTimeoutOrNull
import mk.ukim.finki.zborle.core.presentation.UiText
import mk.ukim.finki.zborle.core.presentation.ZborleTheme
import mk.ukim.finki.zborle.core.presentation.composables.MacedonianKeyboard
import mk.ukim.finki.zborle.game.domain.models.GameStatus
import mk.ukim.finki.zborle.game.presentation.composables.ZborleBoard
import mk.ukim.finki.zborle.game.presentation.composables.ZborleDialog
import mk.ukim.finki.zborle.game.presentation.composables.ZborleToolbar
import mk.ukim.finki.zborle.game.presentation.composables.guessAttemptsPreview
import mk.ukim.finki.zborle.game.presentation.composables.letterInputStatePreview
import mk.ukim.finki.zborle.game.presentation.uistate.GameState
import org.jetbrains.compose.resources.getString
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel
import org.koin.core.parameter.parametersOf
import zborle.shared.generated.resources.Res
import zborle.shared.generated.resources.no_ownership
import zborle.shared.generated.resources.offline_game
import kotlin.time.Duration.Companion.milliseconds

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
        viewModel.onResume()
        onPauseOrDispose { viewModel.stopObservingNewDay() }
    }
    GameScreen(
        uiState = viewModel.uiState.collectAsStateWithLifecycle().value,
        onInputEntered = viewModel::onLetterInput,
        onInputRemoved = viewModel::onBackspaceClicked,
        onDialogDismiss = viewModel::onDismissDialog,
        onHowToPlayClicked = viewModel::onHowToPlayClicked,
        onEnterClicked = viewModel::onEnterClicked,
        onStatisticsClicked = viewModel::onPlayerStatisticsClicked,
        onProfileShow = viewModel::onProfileShow,
        onSignOut = onSignOut,
        toastMessageFlow = viewModel.toastMessageFlow,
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
    toastMessageFlow: Flow<UiText>,
) {
    val snackBarHostState = remember { SnackbarHostState() }
    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        Scaffold {
            SnackbarHost(
                hostState = snackBarHostState,
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .statusBarsPadding()
                    .padding(top = 36.dp)
                    .zIndex(1f) // Ensures it renders above other elements
            )
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .navigationBarsPadding()
            ) {
                ZborleToolbar(
                    onHowToIconClick = onHowToPlayClicked,
                    onStatisticsIconClick = onStatisticsClicked,
                    onProfileShow = onProfileShow,
                )

                Box {
                    Column(modifier = Modifier.fillMaxSize()) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(16.dp),
                            contentAlignment = Alignment.Center,
                        ) {
                            if (!uiState.isOnline) {
                                OfflinePlayInfo()
                            }
                        }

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
                        Spacer(modifier = Modifier.height(12.dp))

                    }
                    if (uiState.isReadOnly) {
                        NoOwnershipOverlay()
                    }
                }
            }
            uiState.dialog?.let { dialog ->
                ZborleDialog(
                    dialog = dialog,
                    onDismissRequest = onDialogDismiss,
                    onSignOut = onSignOut,
                )
            }
        }


        LaunchedEffect(toastMessageFlow) {
            toastMessageFlow.collectLatest { toastMessageText ->
                val toastMessage = when (toastMessageText) {
                    is UiText.DynamicString -> toastMessageText.value
                    is UiText.StringResourceId -> getString(toastMessageText.id)
                }
                withTimeoutOrNull(1_500L.milliseconds) {
                    snackBarHostState.showSnackbar(toastMessage, duration = SnackbarDuration.Short)
                }
            }
        }
    }
}

@Composable
private fun OfflinePlayInfo() {
    Row(
        modifier =
            Modifier
                .padding(horizontal = 8.dp, vertical = 4.dp)
                .clip(RoundedCornerShape(6.dp))
                .background(color = ZborleTheme.textColors.error.copy(alpha = 0.2f))
                .border(
                    width = 1.dp,
                    color = ZborleTheme.textColors.error,
                    shape = RoundedCornerShape(6.dp)
                )
                .padding(horizontal = 8.dp, vertical = 4.dp),
        horizontalArrangement = Arrangement.spacedBy(2.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = Icons.Outlined.Info,
            contentDescription = null,
            tint = ZborleTheme.textColors.error.copy(alpha = 0.7f)
        )
        Text(
            text = stringResource(Res.string.offline_game),
            fontSize = 12.sp,
            lineHeight = 14.sp,
            fontWeight = FontWeight.Light,
            textAlign = TextAlign.Center,
            letterSpacing = -(0.2).sp,
            color = ZborleTheme.textColors.error,
        )
    }
}

@Composable
private fun NoOwnershipOverlay() =
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black.copy(alpha = 0.6f))
            .pointerInput(Unit) {
                detectTapGestures { }
            },
        contentAlignment = Alignment.TopCenter,
    ) {
        Column(
            modifier = Modifier
                .padding(top = 150.dp, start = 32.dp, end = 32.dp, bottom = 32.dp)
                .heightIn(min = 72.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(MaterialTheme.colorScheme.secondary)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ) {
            Text(
                text = stringResource(Res.string.no_ownership),
                fontSize = 18.sp,
                textAlign = TextAlign.Center,
                color = Color.White
            )
        }
    }


@Preview
@Composable
fun GameScreenPreview() =
    ZborleTheme {
        Surface {
            GameScreen(
                uiState = GameState(
                    guessAttempts = guessAttemptsPreview,
                    gameStatus = GameStatus.IN_PROGRESS,
                    letterInputState = letterInputStatePreview,
                    dialog = null,
                    isReadOnly = false,
                    isOnline = false,
                ),
                onInputEntered = {},
                onInputRemoved = {},
                onDialogDismiss = {},
                onEnterClicked = {},
                onStatisticsClicked = {},
                onHowToPlayClicked = {},
                onSignOut = {},
                onProfileShow = {},
                toastMessageFlow = emptyFlow(),
            )
        }
    }

@Preview
@Composable
fun GameScreenReadOnlyPreview() =
    ZborleTheme {
        Surface {
            GameScreen(
                uiState = GameState(
                    guessAttempts = guessAttemptsPreview,
                    gameStatus = GameStatus.IN_PROGRESS,
                    letterInputState = letterInputStatePreview,
                    dialog = null,
                    isReadOnly = true,
                    isOnline = true,
                ),
                onInputEntered = {},
                onInputRemoved = {},
                onDialogDismiss = {},
                onEnterClicked = {},
                onStatisticsClicked = {},
                onHowToPlayClicked = {},
                onSignOut = {},
                onProfileShow = {},
                toastMessageFlow = emptyFlow(),
            )
        }
    }

