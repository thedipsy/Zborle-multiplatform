package mk.ukim.finki.zborle.game.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import mk.ukim.finki.zborle.auth.domain.ObserveAuthStateUseCase
import mk.ukim.finki.zborle.core.presentation.UiText
import mk.ukim.finki.zborle.game.domain.models.CurrentGuessState
import mk.ukim.finki.zborle.game.domain.models.GameRules
import mk.ukim.finki.zborle.game.domain.models.GameStatus
import mk.ukim.finki.zborle.game.domain.models.GuessAttempts
import mk.ukim.finki.zborle.game.domain.models.LetterStatus
import mk.ukim.finki.zborle.game.presentation.uistate.CreateExamplesUseCase
import mk.ukim.finki.zborle.game.presentation.uistate.CreateGameUiState
import mk.ukim.finki.zborle.game.presentation.uistate.DialogState
import mk.ukim.finki.zborle.game.presentation.uistate.GameState

/**
 * ViewModel responsible for managing the Zborle game state and handling player interactions.
 *
 * @param createExamples Use case that provides example guesses for the game instructions.
 * @property createUiState Use case that combines the current game data into a [GameState].
 */
class GameViewModel(
    observeAuthState: ObserveAuthStateUseCase,
    createExamples: CreateExamplesUseCase = CreateExamplesUseCase(),
    private val createUiState: CreateGameUiState = CreateGameUiState(),
) : ViewModel() {

    private val guessExamples = createExamples()

    private val currentGuess = MutableStateFlow(CurrentGuessState())
    private val guessAttempts: MutableStateFlow<GuessAttempts> = MutableStateFlow(listOf())
    private val letterInputState = MutableStateFlow(initialLetterInputState)
    private val dialog: MutableStateFlow<DialogState?> = MutableStateFlow(null)
    private val error: MutableStateFlow<UiText?> = MutableStateFlow(null)
    private val gameStatus = MutableStateFlow(GameStatus.IN_PROGRESS)
    private var isGameInitialized = false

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
        createUiState::invoke,
    ).combine(error) { uiState, error ->
        uiState.copy(errorMessage = error)
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.Eagerly,
        initialValue = createUiState(
            currentGuess = currentGuess.value,
            guessAttempts = guessAttempts.value,
            letterInputState = letterInputState.value,
            dialogState = dialog.value,
            gameStatus = gameStatus.value,
        )
    )

    /**
     * Invoked when the user inputs a letter.
     *
     * @param letter The letter entered by the player.
     */
    fun onLetterInput(letter: String) {
        if (gameStatus.value != GameStatus.IN_PROGRESS || currentGuess.value.word.length == GameRules.WORD_LENGTH) return

        val updatedCurrentWord = currentGuess.value.word.plus(letter)
        currentGuess.update { it.copy(word = updatedCurrentWord) }
    }

    /**
     * Invoked when the user removes a letter.
     */
    fun onBackspaceClicked() {
        if (gameStatus.value != GameStatus.IN_PROGRESS || currentGuess.value.word.isEmpty()) return

        val updatedCurrentWord = currentGuess.value.word.dropLast(1)
        currentGuess.update {
            it.copy(word = updatedCurrentWord)
        }
    }

    /** Invoked when the user clicks on the question mark on top left corner. */
    fun onHowToPlayClicked() {
        dialog.value = DialogState.HowToPlay(guessExamples = guessExamples)
    }

    /** Invoked when the user clicks on the profile on top right corner. */
    fun onProfileShow() {
        val user = currentUser.value ?: return

        dialog.value = DialogState.Profile(
            email = user.email,
            name = user.displayName
        )
    }

    /**
     * Invoked when the user dismisses a dialog.
     */
    fun onDismissDialog() {
        dialog.value = null
    }

    private fun checkIfLost() =
        guessAttempts.value.size == GameRules.MAX_ATTEMPTS && !checkIfWon()

    private fun checkIfWon() =
        guessAttempts.value.lastOrNull()?.results?.all { it.status == LetterStatus.CORRECT }
            ?: false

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