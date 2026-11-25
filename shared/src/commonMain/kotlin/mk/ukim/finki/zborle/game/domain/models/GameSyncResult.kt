package mk.ukim.finki.zborle.game.domain.models

sealed interface GameSyncResult {

    data class Success(val progress: SavedGameProgress) : GameSyncResult

    data class ReadOnly(val progress: SavedGameProgress) : GameSyncResult

    data object NothingToSync : GameSyncResult

    data object Offline : GameSyncResult

    data object Error : GameSyncResult

}