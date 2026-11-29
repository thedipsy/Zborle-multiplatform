package mk.ukim.finki.zborle.game.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.plusmobileapps.konnectivity.Konnectivity
import kotlinx.coroutines.Job
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlinx.datetime.DateTimeUnit
import kotlinx.datetime.TimeZone
import kotlinx.datetime.atStartOfDayIn
import kotlinx.datetime.plus
import kotlinx.datetime.toLocalDateTime
import mk.ukim.finki.zborle.auth.domain.ObserveAuthStateUseCase
import mk.ukim.finki.zborle.core.domain.models.Outcome
import mk.ukim.finki.zborle.core.presentation.UiText
import mk.ukim.finki.zborle.core.presentation.utils.combine
import mk.ukim.finki.zborle.game.domain.CheckWordResult
import mk.ukim.finki.zborle.game.domain.LoadProgressUseCase
import mk.ukim.finki.zborle.game.domain.SaveProgressUseCase
import mk.ukim.finki.zborle.game.domain.StartGameUseCase
import mk.ukim.finki.zborle.game.domain.SubmitGuessUseCase
import mk.ukim.finki.zborle.game.domain.SyncGameProgressUseCase
import mk.ukim.finki.zborle.game.domain.models.CurrentGuessState
import mk.ukim.finki.zborle.game.domain.models.GameRules
import mk.ukim.finki.zborle.game.domain.models.GameStatus
import mk.ukim.finki.zborle.game.domain.models.GameSyncResult
import mk.ukim.finki.zborle.game.domain.models.GuessAttempts
import mk.ukim.finki.zborle.game.domain.models.GuessState
import mk.ukim.finki.zborle.game.domain.models.LetterStatus
import mk.ukim.finki.zborle.game.domain.models.SavedGameProgress
import mk.ukim.finki.zborle.game.presentation.uistate.CreateExamplesUseCase
import mk.ukim.finki.zborle.game.presentation.uistate.CreateGameUiState
import mk.ukim.finki.zborle.game.presentation.uistate.DialogState
import mk.ukim.finki.zborle.game.presentation.uistate.GameState
import mk.ukim.finki.zborle.game.utils.getCurrentDayId
import mk.ukim.finki.zborle.statistics.domain.GetPlayerStatisticsUseCase
import zborle.shared.generated.resources.Res
import zborle.shared.generated.resources.error_not_enough_letters
import kotlin.time.Clock
import kotlin.time.Duration.Companion.milliseconds

/**
 * ViewModel responsible for managing the Zborle game state and handling player interactions.
 *
 * @param createExamples Use case that provides example guesses for the game instructions.
 * @property createUiState Use case that combines the current game data into a [GameState].
 */
class GameViewModel(
    private val userId: String,
    private val startGame: StartGameUseCase,
    private val createUiState: CreateGameUiState,
    private val submitGuess: SubmitGuessUseCase,
    private val saveProgress: SaveProgressUseCase,
    private val loadProgress: LoadProgressUseCase,
    private val syncGameProgress: SyncGameProgressUseCase,
    private val getPlayerStatistics: GetPlayerStatisticsUseCase,
    konnectivity: Konnectivity,
    observeAuthState: ObserveAuthStateUseCase,
    createExamples: CreateExamplesUseCase,
) : ViewModel() {

    private val guessExamples = createExamples()

    private val currentGuess = MutableStateFlow(CurrentGuessState())
    private val guessAttempts: MutableStateFlow<GuessAttempts> = MutableStateFlow(listOf())
    private val letterInputState = MutableStateFlow(initialLetterInputState)
    private val dialog: MutableStateFlow<DialogState?> = MutableStateFlow(null)
    private val gameStatus = MutableStateFlow(GameStatus.IN_PROGRESS)
    private val isReadOnly = MutableStateFlow(false)
    private var isSyncing = false
    private var observeNewDayJob: Job? = null
    private var currentDayId = getCurrentDayId()

    private val _toastMessage = Channel<UiText>(Channel.BUFFERED)
    val toastMessageFlow = _toastMessage.receiveAsFlow()

    val currentUser = observeAuthState()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.Eagerly,
            initialValue = null
        )

    /**
     * Observable UI state.
     */
    val uiState = combine(
        currentGuess,
        guessAttempts,
        letterInputState,
        dialog,
        gameStatus,
        isReadOnly,
        konnectivity.isConnectedState,
        createUiState::invoke,
    ).stateIn(
        scope = viewModelScope,
        started = SharingStarted.Eagerly,
        initialValue = createUiState(
            currentGuess = currentGuess.value,
            guessAttempts = guessAttempts.value,
            letterInputState = letterInputState.value,
            dialogState = dialog.value,
            gameStatus = gameStatus.value,
            isReadOnly = isReadOnly.value,
            isOnline = konnectivity.isConnected,
        )
    )

    init {
        viewModelScope.launch {
            startGame()
            restoreGameProgress()
            sync()
        }
    }

    /**
     * Invoked when the USER inputs a letter.
     *
     * @param letter The letter entered by the player.
     */
    fun onLetterInput(letter: String) {
        if (gameStatus.value != GameStatus.IN_PROGRESS || currentGuess.value.word.length == GameRules.WORD_LENGTH) return

        val updatedCurrentWord = currentGuess.value.word.plus(letter)
        currentGuess.update { it.copy(word = updatedCurrentWord) }
    }

    /**
     * Invoked when the USER removes a letter.
     */
    fun onBackspaceClicked() {
        if (gameStatus.value != GameStatus.IN_PROGRESS || currentGuess.value.word.isEmpty()) return

        val updatedCurrentWord = currentGuess.value.word.dropLast(1)
        currentGuess.update {
            it.copy(word = updatedCurrentWord)
        }
    }

    fun onEnterClicked() {
        if (gameStatus.value != GameStatus.IN_PROGRESS || isSyncing || isReadOnly.value) return
        if (!currentGuess.value.isComplete) {
            _toastMessage.trySend(UiText.StringResourceId(Res.string.error_not_enough_letters))
            return
        }
        gameStatus.value = GameStatus.IN_PROGRESS
        viewModelScope.launch {
            val outcome =
                submitGuess(guess = currentGuess.value.word, guessAttempts.value.map { it.word })

            when (outcome) {
                is CheckWordResult.Error.AlreadyGuessed,
                is CheckWordResult.Error.WordNotFound -> {
                    _toastMessage.trySend(UiText.StringResourceId(outcome.errorMessage))
                }

                is CheckWordResult.Success -> {
                    val newWord = outcome.guess

                    guessAttempts.value += newWord

                    updateLetterInputState(newWord)
                    clearCurrentGuess()

                    val hasWon = checkIfWon()
                    val hasLost = checkIfLost()
                    if (hasWon) {
                        gameStatus.value = GameStatus.WON
                    } else if (hasLost) {
                        gameStatus.value = GameStatus.LOST
                    }

                    saveProgress(
                        userId = userId,
                        guesses = guessAttempts.value,
                        gameStatus = gameStatus.value,
                    )
                    sync()

                    showAnimationIfGameFinished(hasWon, hasLost)
                }
            }
        }
    }

    /**
     * Invoked when the user clicks on player statistics dialog.
     */
    fun onPlayerStatisticsClicked() {
        viewModelScope.launch {
            dialog.value = DialogState.Statistics.Loading

            when (val outcome = getPlayerStatistics()) {
                is Outcome.Success ->
                    dialog.value = DialogState.Statistics.Content(statistics = outcome.data)

                is Outcome.Failure -> {
                    dialog.value = DialogState.Statistics.Error(outcome.error.errorMessage)
                }
            }
        }
    }


    /** Invoked when the USER clicks on the question mark on top left corner. */
    fun onHowToPlayClicked() {
        dialog.value = DialogState.HowToPlay(guessExamples = guessExamples)
    }

    /** Invoked when the USER clicks on the profile on top right corner. */
    fun onProfileShow() {
        val user = currentUser.value ?: return

        dialog.value = DialogState.Profile(
            email = user.email,
            name = user.displayName
        )
    }

    /**
     * Invoked when the USER dismisses a dialog.
     */
    fun onDismissDialog() {
        dialog.value = null
    }

    /**
     * Observes when a new day arrives to update the daily word.
     */
    fun observeNewDay() {
        observeNewDayJob?.cancel()

        observeNewDayJob = viewModelScope.launch {
            while (isActive) {
                val dayId = getCurrentDayId()

                if (dayId != currentDayId) {
                    currentDayId = dayId
                    resetDailyGame()
                }

                val timeZone = TimeZone.currentSystemDefault()
                val now = Clock.System.now()
                val today = Clock.System.now()
                    .toLocalDateTime(timeZone)
                    .date

                val nextMidnight = today
                    .plus(1, DateTimeUnit.DAY)
                    .atStartOfDayIn(timeZone)

                val delayMillis = (nextMidnight - now)
                    .inWholeMilliseconds
                    .coerceAtLeast(1L)

                delay(delayMillis.milliseconds)
            }
        }
    }

    /**
     * Stops observing the new day while the app is in the background.
     */
    fun stopObservingNewDay() {
        observeNewDayJob?.cancel()
        observeNewDayJob = null
    }

    private fun sync() {
        viewModelScope.launch {
            isSyncing = true
            when (val result = syncGameProgress(userId = userId)) {
                is Outcome.Failure -> Unit

                is Outcome.Success -> {
                    when (result.data) {
                        is GameSyncResult.Success -> restoreProgress(result.data.progress)
                        is GameSyncResult.ReadOnly -> restoreProgress(result.data.progress)

                        GameSyncResult.NothingToSync,
                        GameSyncResult.Offline -> Unit

                        is GameSyncResult.Error -> Unit
                    }
                }
            }
            isSyncing = false
        }
    }

    private suspend fun restoreGameProgress() {
        val progress = loadProgress(userId)
        progress?.let(::restoreProgress)
    }

    private suspend fun resetDailyGame() {
        isReadOnly.value = false
        currentGuess.value = CurrentGuessState()
        guessAttempts.value = emptyList()
        letterInputState.value = initialLetterInputState
        gameStatus.value = GameStatus.IN_PROGRESS

        startGame()
        restoreGameProgress()
        sync()
    }

    private fun clearCurrentGuess() {
        currentGuess.value = CurrentGuessState("")
    }

    private fun updateLetterInputState(newWord: GuessState) {
        letterInputState.update { currentState ->
            LinkedHashMap(currentState).apply {
                newWord.results.forEach { (letter, newStatus) ->
                    val key = letter.uppercase()
                    val currentStatus = this[key] ?: return@forEach

                    if (newStatus.priority() > currentStatus.priority()) {
                        this[key] = newStatus
                    }
                }
            }
        }
    }

    private fun LetterStatus.priority(): Int = when (this) {
        LetterStatus.DEFAULT -> 0
        LetterStatus.NOT_CORRECT -> 1
        LetterStatus.PARTIALLY_CORRECT -> 2
        LetterStatus.CORRECT -> 3
    }

    private fun checkIfLost() =
        guessAttempts.value.size == GameRules.MAX_ATTEMPTS && !checkIfWon()

    private fun checkIfWon() =
        guessAttempts.value.lastOrNull()?.results?.all { it.status == LetterStatus.CORRECT }
            ?: false

    private suspend fun showAnimationIfGameFinished(hasWon: Boolean, hasLost: Boolean) {
        if (hasWon) {
            delay(1500L.milliseconds)
            dialog.value = DialogState.Congratulations
        } else if (hasLost) {
            delay(1500L.milliseconds)
            dialog.value = DialogState.GameOver
        }
    }

    private fun restoreProgress(progress: SavedGameProgress) {
        guessAttempts.value = progress.guesses
        gameStatus.value = progress.status
        isReadOnly.value = progress.readOnly

        currentGuess.value = CurrentGuessState()
        letterInputState.value = initialLetterInputState

        progress.guesses.forEach { guess ->
            updateLetterInputState(guess)
        }
    }

    fun onResume() {
        observeNewDay()
        sync()
    }

    companion object {
        private val MACEDONIAN_KEYBOARD = listOf(
            "Љ", "Њ", "Е", "Р", "Т", "S", "У", "И", "О", "П", "Ш", "Ѓ", "Ж",
            "А", "С", "Д", "Ф", "Г", "Х", "Ј", "К", "Л", "Ч", "Ќ",
            "З", "Џ", "Ц", "В", "Б", "Н", "М"
        )
        private val initialLetterInputState =
            LinkedHashMap(MACEDONIAN_KEYBOARD.associateWith { LetterStatus.DEFAULT })
    }
}