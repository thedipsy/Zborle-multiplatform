package mk.ukim.finki.zborle.core.di

import WordDictionaryDefaultRepository
import com.plusmobileapps.konnectivity.Konnectivity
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
import mk.ukim.finki.zborle.core.data.mappers.GeneralErrorMapper
import mk.ukim.finki.zborle.core.network.HttpClientFactory
import mk.ukim.finki.zborle.core.domain.mappers.ErrorMapper
import mk.ukim.finki.zborle.game.data.GameProgressDefaultRepository
import mk.ukim.finki.zborle.game.data.local.DeviceIdProvider
import mk.ukim.finki.zborle.game.data.local.GameProgressLocalDataSource
import mk.ukim.finki.zborle.game.data.local.WordDictionaryDefaultLocalDataSource
import mk.ukim.finki.zborle.game.data.local.WordDictionaryLocalDataSource
import mk.ukim.finki.zborle.game.data.remote.GameProgressRemoteDataSource
import mk.ukim.finki.zborle.game.domain.GameProgressRepository
import mk.ukim.finki.zborle.game.domain.LoadProgressUseCase
import mk.ukim.finki.zborle.game.domain.SaveProgressUseCase
import mk.ukim.finki.zborle.game.domain.StartGameUseCase
import mk.ukim.finki.zborle.game.domain.SubmitGuessUseCase
import mk.ukim.finki.zborle.game.domain.SyncGameProgressUseCase
import mk.ukim.finki.zborle.game.domain.WordDictionaryRepository
import mk.ukim.finki.zborle.game.presentation.GameViewModel
import mk.ukim.finki.zborle.game.presentation.uistate.CreateExamplesUseCase
import mk.ukim.finki.zborle.game.presentation.uistate.CreateGameUiState
import mk.ukim.finki.zborle.notifications.data.NotificationDataSource
import mk.ukim.finki.zborle.notifications.data.NotificationRemoteDataSource
import mk.ukim.finki.zborle.notifications.domain.RegisterDeviceUseCase
import mk.ukim.finki.zborle.notifications.domain.UnregisterDeviceUseCase
import mk.ukim.finki.zborle.statistics.data.StatisticsDataSource
import mk.ukim.finki.zborle.statistics.data.StatisticsRemoteDataSource
import mk.ukim.finki.zborle.statistics.data.StatisticsRemoteRepository
import mk.ukim.finki.zborle.statistics.data.mappers.PlayerStatisticsMapper
import mk.ukim.finki.zborle.statistics.domain.GetPlayerStatisticsUseCase
import mk.ukim.finki.zborle.statistics.domain.StatisticsRepository
import mk.ukim.finki.zborle.user.data.UserDataSource
import mk.ukim.finki.zborle.user.data.UserDefaultRepository
import mk.ukim.finki.zborle.user.data.UserRemoteDataSource
import mk.ukim.finki.zborle.user.domain.CreateUserUseCase
import mk.ukim.finki.zborle.user.domain.UserRepository
import org.koin.core.module.dsl.viewModel
import org.koin.core.qualifier.named
import org.koin.dsl.module

val dataSourceQualifier = named("gameDataStore")

val networkModule = module {
    single {
        HttpClientFactory.create(
            baseUrl = "http://<add-your-ip-address-here>:8080/",
            authRepository = get(),
        )
    }

    single { Konnectivity() }
}

/**
 * Defines dependencies for game feature.
 */
val gameModule = module {
    single { DeviceIdProvider(get(dataSourceQualifier)) }

    single<WordDictionaryLocalDataSource> { WordDictionaryDefaultLocalDataSource() }
    single<WordDictionaryRepository> { WordDictionaryDefaultRepository(get()) }

    single { GameProgressRemoteDataSource(get()) }
    single<GameProgressLocalDataSource> { GameProgressLocalDataSource(get(dataSourceQualifier)) }
    single<GameProgressRepository> {
        val wordRepository: WordDictionaryRepository = get()

        GameProgressDefaultRepository(
            localDataSource = get(),
            remoteDataSource = get(),
            deviceIdProvider = get(),
            getDailyWord = { _ ->
                wordRepository.getDailyWord()
            },
        )
    }

    single { PlayerStatisticsMapper() }
    single<StatisticsDataSource> { StatisticsRemoteDataSource(get()) }
    single<StatisticsRepository> { StatisticsRemoteRepository(get(), get()) }


    factory { CreateExamplesUseCase() }
    factory { CreateGameUiState() }
    factory { StartGameUseCase(get()) }
    factory { SubmitGuessUseCase(get()) }
    factory { SaveProgressUseCase(get()) }
    factory { LoadProgressUseCase(get()) }
    factory { SyncGameProgressUseCase(get(), get()) }
    factory { GetPlayerStatisticsUseCase(get(), get()) }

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
            syncGameProgress = get(),
            getPlayerStatistics = get(),
            konnectivity = get(),
        )
    }
}

val generalModule = module {
    single<ErrorMapper> { GeneralErrorMapper() }
}

val userModule = module {
    single<UserDataSource> { UserRemoteDataSource(get()) }
    single<UserRepository> { UserDefaultRepository(get()) }

    factory { CreateUserUseCase(get(), get()) }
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
            createUser = get(),
            registerDeviceUseCase = get(),
            unregisterDeviceUseCase = get(),
        )
    }
}

val notificationModule = module {
    single<NotificationDataSource> { NotificationRemoteDataSource(get()) }

    factory { RegisterDeviceUseCase(get()) }
    factory { UnregisterDeviceUseCase(get()) }
}