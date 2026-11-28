package mk.ukim.finki.zborle

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import mk.ukim.finki.zborle.auth.presentation.AuthScreen
import mk.ukim.finki.zborle.auth.presentation.AuthViewModel
import mk.ukim.finki.zborle.auth.presentation.EmailVerificationScreen
import mk.ukim.finki.zborle.auth.presentation.uiState.UserAuthState
import mk.ukim.finki.zborle.core.di.authModule
import mk.ukim.finki.zborle.core.di.gameModule
import mk.ukim.finki.zborle.core.di.generalModule
import mk.ukim.finki.zborle.core.di.networkModule
import mk.ukim.finki.zborle.core.di.notificationModule
import mk.ukim.finki.zborle.core.di.platformModule
import mk.ukim.finki.zborle.core.di.userModule
import mk.ukim.finki.zborle.core.presentation.SessionViewModelScope
import mk.ukim.finki.zborle.core.presentation.ZborleTheme
import mk.ukim.finki.zborle.game.presentation.GameScreen
import mk.ukim.finki.zborle.startup.StartupScreen
import org.koin.compose.KoinApplication
import org.koin.compose.viewmodel.koinViewModel
import org.koin.dsl.koinConfiguration

@Composable
fun App(
    onGoogleSignIn: (
        onStarted: () -> Unit,
        onSuccess: (idToken: String, accessToken: String?) -> Unit,
        onCancelled: () -> Unit,
        onError: () -> Unit,
    ) -> Unit,
) {
    val platformModule = platformModule()
    KoinApplication(
        configuration = koinConfiguration(
            declaration = {
                modules(
                    networkModule,
                    generalModule,
                    userModule,
                    gameModule,
                    authModule,
                    notificationModule,
                    platformModule,
                )
            }
        ),
        content = {
            val authViewModel: AuthViewModel = koinViewModel()
            val authUiState by authViewModel.uiState.collectAsStateWithLifecycle()

            ZborleTheme {
                when (val authState = authUiState.authState) {
                    UserAuthState.Loading -> {
                        StartupScreen()
                    }

                    UserAuthState.Unauthenticated -> {
                        AuthScreen(
                            viewModel = authViewModel,
                            onGoogleSignIn = onGoogleSignIn,
                        )
                    }

                    is UserAuthState.Authenticated -> {
                        if (authState.isVerified) {
                            SessionViewModelScope(userId = authState.userId) {
                                GameScreen(
                                    userId = authState.userId,
                                    onSignOut = authViewModel::signOut,
                                )
                            }
                        } else {
                            EmailVerificationScreen(
                                email = authState.email,
                                onVerifyEmail = authViewModel::verifyEmail,
                                onSendAgain = authViewModel::sendEmailVerification,
                                onSignOut = authViewModel::signOut,
                            )
                        }
                    }
                }
            }
        }
    )
}
