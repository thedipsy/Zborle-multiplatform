package mk.ukim.finki.zborle.auth.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.zIndex
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.emptyFlow
import mk.ukim.finki.zborle.auth.presentation.composables.LoginContent
import mk.ukim.finki.zborle.auth.presentation.composables.RegisterContent
import mk.ukim.finki.zborle.auth.presentation.uiState.AuthUiState
import mk.ukim.finki.zborle.auth.presentation.uiState.UserAuthState
import mk.ukim.finki.zborle.core.presentation.ZborleTheme
import mk.ukim.finki.zborle.core.presentation.composables.ZborleHeader
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel
import zborle.shared.generated.resources.Res
import zborle.shared.generated.resources.password_reset_sent

/**
 * Displays the authentication screen for signing in or creating an account.
 *
 * @param viewModel ViewModel managing authentication state and actions.
 * @param onGoogleSignIn Starts the platform-specific Google sign-in flow.
 */
@Composable
fun AuthScreen(
    viewModel: AuthViewModel = koinViewModel(),
    onGoogleSignIn: (
        onStarted: () -> Unit,
        onSuccess: (idToken: String, accessToken: String?) -> Unit,
        onCancelled: () -> Unit,
        onError: () -> Unit,
    ) -> Unit,
) = AuthScreen(
    uiState = viewModel.uiState.collectAsStateWithLifecycle().value,
    onEmailTextChanged = viewModel::onEmailTextChanged,
    onEmailFocusChanged = viewModel::onEmailFocusChanged,
    onPasswordTextChanged = viewModel::onPasswordTextChanged,
    onPasswordFocusChanged = viewModel::onPasswordFocusChanged,
    onConfirmPasswordChanged = viewModel::onConfirmPasswordTextChanged,
    onAuthModeToggle = viewModel::onAuthModeToggle,
    onSubmitClicked = viewModel::onSubmitClicked,
    onGoogleSignIn = {
        onGoogleSignIn(
            viewModel::onGoogleSignInStarted,
            viewModel::onGoogleSignIn,
            viewModel::onGoogleSignInCancelled,
            viewModel::onGoogleSignInError,
        )
    },
    onForgotPasswordClicked = viewModel::onForgotPasswordClicked,
    showToastMessageFlow = viewModel.showToastMessage,
)

@Composable
private fun AuthScreen(
    uiState: AuthUiState,
    onEmailTextChanged: (String) -> Unit,
    onEmailFocusChanged: (Boolean) -> Unit,
    onPasswordTextChanged: (String) -> Unit,
    onPasswordFocusChanged: (Boolean) -> Unit,
    onConfirmPasswordChanged: (String) -> Unit,
    onGoogleSignIn: () -> Unit,
    onSubmitClicked: () -> Unit,
    onAuthModeToggle: () -> Unit,
    onForgotPasswordClicked: () -> Unit,
    showToastMessageFlow: Flow<Unit>,
) {
    Box(modifier = Modifier.fillMaxSize()) {
        val snackBarHostState = remember { SnackbarHostState() }
        Scaffold {
            SnackbarHost(
                hostState = snackBarHostState,
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .statusBarsPadding()
                    .padding(top = 82.dp)
                    .zIndex(1f) // Ensures it renders above other elements
            )
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .statusBarsPadding()
                    .imePadding()
                    .navigationBarsPadding()
                    .padding(all = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(20.dp, Alignment.CenterVertically),
            ) {
                ZborleHeader()

                when (uiState) {
                    is AuthUiState.Login -> LoginContent(
                        uiState = uiState,
                        onEmailTextChanged = onEmailTextChanged,
                        onEmailFocusChanged = onEmailFocusChanged,
                        onPasswordTextChanged = onPasswordTextChanged,
                        onPasswordFocusChanged = onPasswordFocusChanged,
                        onGoogleSignIn = onGoogleSignIn,
                        onSubmitClicked = onSubmitClicked,
                        onAuthModeToggle = onAuthModeToggle,
                        onForgotPasswordClicked = onForgotPasswordClicked,
                    )

                    is AuthUiState.Register -> RegisterContent(
                        uiState = uiState,
                        onEmailTextChanged = onEmailTextChanged,
                        onEmailFocusChanged = onEmailFocusChanged,
                        onPasswordTextChanged = onPasswordTextChanged,
                        onPasswordFocusChanged = onPasswordFocusChanged,
                        onConfirmPasswordChanged = onConfirmPasswordChanged,
                        onSubmitClicked = onSubmitClicked,
                        onAuthModeToggle = onAuthModeToggle,
                        onGoogleSignIn = onGoogleSignIn,
                    )
                }
            }
            if (uiState.isGoogleLoading || uiState.isLoading) {
                Box(
                    modifier =
                        Modifier.fillMaxSize()
                            .background(Color.Black.copy(alpha = 0.3f))
                )
            }

            val toastMessage = stringResource(Res.string.password_reset_sent)

            LaunchedEffect(showToastMessageFlow) {
                showToastMessageFlow.collectLatest {
                    snackBarHostState.showSnackbar(toastMessage)
                }
            }
        }
    }
}

@Preview
@Composable
fun AuthScreenLoginPreview() =
    ZborleTheme {
        Surface {
            AuthScreen(
                uiState = AuthUiState.Login(authState = UserAuthState.Unauthenticated),
                onSubmitClicked = {},
                onGoogleSignIn = {},
                onEmailTextChanged = {},
                onPasswordTextChanged = {},
                onAuthModeToggle = {},
                onForgotPasswordClicked = {},
                onConfirmPasswordChanged = {},
                onEmailFocusChanged = {},
                onPasswordFocusChanged = {},
                showToastMessageFlow = emptyFlow(),
            )
        }
    }

@Preview
@Composable
fun AuthScreenRegisterPreview() =
    ZborleTheme {
        Surface {
            AuthScreen(
                uiState = AuthUiState.Register(
                    authState = UserAuthState.Unauthenticated,
                ),
                onSubmitClicked = {},
                onGoogleSignIn = {},
                onEmailTextChanged = {},
                onPasswordTextChanged = {},
                onAuthModeToggle = {},
                onForgotPasswordClicked = {},
                onConfirmPasswordChanged = {},
                onEmailFocusChanged = {},
                onPasswordFocusChanged = {},
                showToastMessageFlow = emptyFlow(),
            )
        }
    }