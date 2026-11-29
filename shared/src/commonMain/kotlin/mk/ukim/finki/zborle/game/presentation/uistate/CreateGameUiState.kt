package mk.ukim.finki.zborle.game.presentation.uistate

import mk.ukim.finki.zborle.game.domain.models.CurrentGuessState
import mk.ukim.finki.zborle.game.domain.models.GameRules
import mk.ukim.finki.zborle.game.domain.models.GameStatus
import mk.ukim.finki.zborle.game.domain.models.GuessAttempts
import mk.ukim.finki.zborle.game.domain.models.GuessState
import mk.ukim.finki.zborle.game.domain.models.LetterResult
import mk.ukim.finki.zborle.game.domain.models.LetterStatus

/**
 * Creates a [GameState] from the current game data, preparing the guess board
 * for display by ensuring it contains a row for each allowed attempt.
 */
class CreateGameUiState {


    /**
     * Creates the game UI state by combining the current guess, submitted attempts,
     * keyboard state, dialog state, game status, and device connectivity information.
     *
     * @param currentGuess The word currently being entered by the player.
     * @param guessAttempts The guesses submitted during the current game.
     * @param letterInputState The current keyboard letter statuses.
     * @param dialogState The dialog to display, or `null` if no dialog is visible.
     * @param gameStatus The current status of the game.
     * @param isReadOnly Whether the game is displayed in read-only mode, preventing further player input.
     * @param isOnline Whether the device currently has an active internet connection.
     * @return The prepared game UI state.
     */
    operator fun invoke(
        currentGuess: CurrentGuessState,
        guessAttempts: GuessAttempts,
        letterInputState: LinkedHashMap<String, LetterStatus>,
        dialogState: DialogState?,
        gameStatus: GameStatus,
        isReadOnly: Boolean,
        isOnline: Boolean,
    ): GameState {
        val attempts = buildList(GameRules.MAX_ATTEMPTS) {
            addAll(guessAttempts.take(GameRules.MAX_ATTEMPTS))

            if (size < GameRules.MAX_ATTEMPTS && currentGuess.word.isNotEmpty()) {
                add(currentGuess.toGuessState())
            }

            repeat(GameRules.MAX_ATTEMPTS - size) {
                add(emptyGuess)
            }
        }


        return GameState(
            guessAttempts = attempts,
            gameStatus = gameStatus,
            letterInputState = letterInputState.toList(),
            dialog = dialogState,
            isReadOnly = isReadOnly,
            isOnline = isOnline,
        )
    }


    private fun CurrentGuessState.toGuessState() =
        GuessState(
            word = word,
            results = word.map { letter ->
                LetterResult(
                    letter = letter,
                    status = LetterStatus.DEFAULT,
                )
            } + List(5 - word.length) { emptyResult },
        )


    companion object {
        private val emptyResult = LetterResult(
            letter = ' ',
            status = LetterStatus.DEFAULT,
        )
        val emptyGuess = GuessState(
            word = "",
            results = List(GameRules.WORD_LENGTH) { emptyResult },
        )

    }
}