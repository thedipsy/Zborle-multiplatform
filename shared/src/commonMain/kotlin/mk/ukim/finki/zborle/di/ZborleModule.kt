package mk.ukim.finki.zborle.di

import mk.ukim.finki.zborle.auth.data.FirebaseAuthRepository
import mk.ukim.finki.zborle.auth.data.mappers.FirebaseAuthErrorMapper
import mk.ukim.finki.zborle.auth.domain.AuthRepository
import mk.ukim.finki.zborle.auth.domain.ObserveAuthStateUseCase
import mk.ukim.finki.zborle.auth.domain.RegisterWithEmailUseCase
import mk.ukim.finki.zborle.auth.domain.ResetEmailPasswordUseCase
import mk.ukim.finki.zborle.auth.domain.SendEmailVerificationUseCase
import mk.ukim.finki.zborle.auth.domain.SignInWithEmailUseCase
import mk.ukim.finki.zborle.auth.domain.SignInWithGoogleUseCase
import mk.ukim.finki.zborle.auth.domain.SignOutUseCase
import mk.ukim.finki.zborle.auth.domain.VerifyEmailUseCase
import mk.ukim.finki.zborle.auth.domain.mappers.AuthErrorMapper
import mk.ukim.finki.zborle.auth.presentation.AuthViewModel
import mk.ukim.finki.zborle.game.presentation.GameViewModel
import mk.ukim.finki.zborle.game.presentation.uistate.CreateExamplesUseCase
import mk.ukim.finki.zborle.game.presentation.uistate.CreateGameUiState
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

/**
 * Defines dependencies for game feature.
 */
val gameModule = module {
    factory { CreateExamplesUseCase() }
    factory { CreateGameUiState() }
    viewModel {
        GameViewModel(
            observeAuthState = get(),
            createExamples = get(),
            createUiState = get(),
        )
    }
}

/**
 * Defines dependencies for authentication feature.
 */
val authModule = module {
    single<AuthRepository> { FirebaseAuthRepository() }
    single<AuthErrorMapper> { FirebaseAuthErrorMapper() }

    factory { ObserveAuthStateUseCase(get()) }
    factory { RegisterWithEmailUseCase(get(), get()) }
    factory { ResetEmailPasswordUseCase(get(), get()) }
    factory { SendEmailVerificationUseCase(get(), get()) }
    factory { SignInWithEmailUseCase(get(), get()) }
    factory { SignInWithGoogleUseCase(get(), get()) }
    factory { SignOutUseCase(get(), get()) }
    factory { VerifyEmailUseCase(get(), get()) }

    viewModel {
        AuthViewModel(
            signInWithEmail = get(),
            registerWithEmail = get(),
            signOut = get(),
            observeAuthState = get(),
            resetEmailPassword = get(),
            signInWithGoogle = get(),
            sendEmailVerification = get(),
            verifyEmail = get(),
        )
    }
}