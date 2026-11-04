package mk.ukim.finki.zborle.game.domain.models

import kotlinx.serialization.Serializable

/**
 * Enum representing the possible statuses of the Zborle game.
 */
@Serializable
enum class GameStatus {

    /** Indicates the game is still in progress. */
    IN_PROGRESS,

    /** Indicates the game has been won by the player. */
    WON,

    /** Indicates the game has been lost by the player. */
    LOST
}