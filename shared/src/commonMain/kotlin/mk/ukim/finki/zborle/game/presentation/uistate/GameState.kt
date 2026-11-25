package mk.ukim.finki.zborle.game.presentation.uistate

import mk.ukim.finki.zborle.core.presentation.UiText
import mk.ukim.finki.zborle.game.domain.models.GameStatus
import mk.ukim.finki.zborle.game.domain.models.GuessAttempts
import mk.ukim.finki.zborle.game.domain.models.LetterStatus

/**
 * Represents the state of a Zborle game.
 *
 * @property guessAttempts A list of guess attempts made by the player.
 * @property gameStatus The current status of the game represented by [GameStatus].
 * @property letterInputState A list containing letters entered by the player and their [LetterStatus].
 * @property dialog The current dialog state, which could be null or one of the [DialogState]s.
 * @property errorMessage An optional error message.
 */
data class GameState(
    val guessAttempts: GuessAttempts,
    val gameStatus: GameStatus,
    val letterInputState: List<Pair<String, LetterStatus>>, // TODO check ?
    val dialog: DialogState?,
    val errorMessage: UiText? = null,
    val isReadOnly: Boolean,
)