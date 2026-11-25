package mk.ukim.finki.zborle.game.domain.models

/**
 * Represents the possible outcomes of game progress synchronization.
 */
sealed interface GameSyncResult {

    /**
     * Indicates that game progress was successfully synchronized.
     *
     * @property progress Synchronized game progress.
     */
    data class Success(val progress: SavedGameProgress) : GameSyncResult

    /**
     * Indicates that the game is owned by another device
     * and the current device has read-only access.
     *
     * @property progress Game progress retrieved from the backend.
     */
    data class ReadOnly(val progress: SavedGameProgress) : GameSyncResult

    /** Indicates that no game progress requires synchronization. */
    data object NothingToSync : GameSyncResult

    /** Indicates that synchronization could not proceed due to unavailable network connectivity. */
    data object Offline : GameSyncResult

    /** Indicates that an unexpected error occurred during synchronization. */
    data object Error : GameSyncResult
}