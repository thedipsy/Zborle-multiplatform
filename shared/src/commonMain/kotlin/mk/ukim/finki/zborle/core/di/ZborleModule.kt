package mk.ukim.finki.zborle.core.di

import WordDictionaryDefaultRepository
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
import mk.ukim.finki.zborle.game.data.WordDictionaryDefaultLocalDataSource
import mk.ukim.finki.zborle.game.data.WordDictionaryLocalDataSource
import mk.ukim.finki.zborle.game.data.GameProgressDefaultRepository
import mk.ukim.finki.zborle.game.domain.GameProgressRepository
import mk.ukim.finki.zborle.game.domain.LoadProgressUseCase
import mk.ukim.finki.zborle.game.domain.SaveProgressUseCase
import mk.ukim.finki.zborle.game.domain.StartGameUseCase
import mk.ukim.finki.zborle.game.domain.SubmitGuessUseCase
import mk.ukim.finki.zborle.game.domain.WordDictionaryRepository
import mk.ukim.finki.zborle.game.presentation.GameViewModel
import mk.ukim.finki.zborle.game.presentation.uistate.CreateExamplesUseCase
import mk.ukim.finki.zborle.game.presentation.uistate.CreateGameUiState
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

/**
 * Defines dependencies for game feature.
 */
val gameModule = module {
    single<WordDictionaryLocalDataSource> { WordDictionaryDefaultLocalDataSource() }
    single<WordDictionaryRepository> { WordDictionaryDefaultRepository(get()) }
    single<GameProgressRepository> { GameProgressDefaultRepository(get()) }

    factory { CreateExamplesUseCase() }
    factory { CreateGameUiState() }
    factory { StartGameUseCase(get()) }
    factory { SubmitGuessUseCase(get()) }
    factory { SaveProgressUseCase(get()) }
    factory { LoadProgressUseCase(get()) }

    viewModel { (userId: String) ->
        GameViewModel(
            userId = userId,
            observeAuthState = get(),
            createExamples = get(),
            createUiState = get(),
            submitGuess = get(),
            startGame = get(),
            saveProgress = get(),
            loadProgress = get(),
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