package mk.ukim.finki.zborle.game.data

import io.ktor.client.plugins.HttpRequestTimeoutException
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.datetime.LocalDate
import mk.ukim.finki.zborle.game.data.local.DeviceIdProvider
import mk.ukim.finki.zborle.game.data.local.GameProgressLocalDataSource
import mk.ukim.finki.zborle.game.data.models.GameProgressRequest
import mk.ukim.finki.zborle.game.data.models.GameProgressResponse
import mk.ukim.finki.zborle.game.data.remote.GameProgressRemoteDataSource
import mk.ukim.finki.zborle.game.domain.GameProgressRepository
import mk.ukim.finki.zborle.game.domain.mappers.toGuessStates
import mk.ukim.finki.zborle.game.domain.mappers.toWords
import mk.ukim.finki.zborle.game.domain.models.GameStatus
import mk.ukim.finki.zborle.game.domain.models.GameSyncResult
import mk.ukim.finki.zborle.game.domain.models.SavedGameProgress

/**
 * Default implementation of [GameProgressRepository].
 *
 * Persists game progress locally using DataStore Preferences.
 * Progress is stored separately for each USER and day,
 * allowing users to resume their daily game.
 *
 * @property dataStore DataStore instance used to persist game progress.
 */
class GameProgressDefaultRepository(
    private val localDataSource: GameProgressLocalDataSource,
    private val remoteDataSource: GameProgressRemoteDataSource,
    private val deviceIdProvider: DeviceIdProvider,
    private val getDailyWord: suspend (Long) -> String,
) : GameProgressRepository {

    private val mutex = Mutex()

    /**
     * Saves the USER's game progress for the specified day.
     *
     * @param userId Unique identifier of the USER.
     * @param dayId Identifier of the game day.
     * @param progress Game progress to persist.
     */
    override suspend fun saveProgress(
        userId: String,
        dayId: Long,
        progress: SavedGameProgress,
    ) = mutex.withLock {
        val existing = localDataSource.loadProgress(userId, dayId)

        if (existing?.readOnly == true) {
            return@withLock
        }

        localDataSource.saveProgress(
            userId = userId,
            dayId = dayId,
            progress =
                progress.copy(
                    readOnly = existing?.readOnly ?: progress.readOnly,
                    revision = existing?.revision ?: progress.revision,
                    originDeviceId = existing?.originDeviceId ?: progress.originDeviceId,
                    syncedGuesses = existing?.syncedGuesses ?: progress.syncedGuesses,
                )
        )
    }

    /**
     * Loads the USER's saved progress for the current day.
     *
     * @param userId Unique identifier of the USER.
     * @return The saved game progress, or `null` if no progress exists.
     */
    override suspend fun loadProgress(userId: String, dayId: Long): SavedGameProgress? =
        mutex.withLock {
            localDataSource.loadProgress(userId = userId, dayId = dayId)
        }

    /**
     * Removes the USER's saved game progress for the specified day.
     *
     * @param userId Unique identifier of the USER.
     * @param dayId Identifier of the game day.
     */
    override suspend fun clearProgress(userId: String, dayId: Long) =
        mutex.withLock {
            localDataSource.clearProgress(userId = userId, dayId = dayId)
        }

    /**
     * Synchronizes locally saved game progress with the backend
     * for the specified user and game day.
     *
     * @param userId Unique identifier of the user.
     * @param dayId Identifier of the game day.
     * @return [GameSyncResult] representing the outcome of synchronization.
     */
    override suspend fun syncProgress(
        userId: String,
        dayId: Long
    ): GameSyncResult =
        mutex.withLock {
            try {
                synchronize(userId, dayId)
            } catch (_: HttpRequestTimeoutException) {
                GameSyncResult.Offline
            } catch (_: Exception) {
                GameSyncResult.Error
            }
        }

    private suspend fun synchronize(userId: String, dayId: Long): GameSyncResult {
        val deviceId = deviceIdProvider.getDeviceId()
        val date = LocalDate.fromEpochDays(dayId.toInt()).toString()

        val localProgress = localDataSource.loadProgress(userId, dayId)
        val serverProgress = remoteDataSource.getProgress(date, deviceId)

        // CASE 1: no server game
        if (serverProgress == null) {
            // SUB-CASE 1: no local game
            if (localProgress == null || localProgress.guesses.isEmpty()) {
                return GameSyncResult.NothingToSync
            }
            // SUB-CASE 2: read-only game
            if (localProgress.readOnly) {
                return GameSyncResult.Error
            }
            // SUB-CASE 2: has valid local game
            val request = GameProgressRequest(
                deviceId = deviceId,
                revision = localProgress.revision,
                guesses = localProgress.guesses.toWords(),
            )
            val newServerProgress = remoteDataSource.syncProgress(date = date, request = request)
            return restoreServerProgress(userId, dayId, deviceId, newServerProgress)
        }

        // CASE 2: another owner
        if (serverProgress.originDeviceId != deviceId) {
            return restoreServerProgress(userId, dayId, deviceId, serverProgress)
        }

        // CASE 3: valid server game, no local game
        if (localProgress == null) {
            return restoreServerProgress(userId, dayId, deviceId, serverProgress)
        }

        // CASE 4: valid server game, valid local game
        // check if sync is needed
        val localWords = localProgress.guesses.toWords()
        val serverWords = serverProgress.guesses
        if (localWords == serverWords) {
            return restoreServerProgress(userId, dayId, deviceId, serverProgress)
        }

        // CASE 5: if backend status is completed, has priority over
        if (serverProgress.status != GameStatus.IN_PROGRESS.name) {
            return restoreServerProgress(userId, dayId, deviceId, serverProgress)
        }

        val isValidExtension =
            localWords.size > serverWords.size && localWords.take(serverWords.size) == serverWords

        if (!isValidExtension) {
            return GameSyncResult.Error
        }

        val saved = remoteDataSource.syncProgress(
            date = date,
            request = GameProgressRequest(
                deviceId = deviceId,
                revision = serverProgress.revision,
                guesses = localWords,
            ),
        )
        return restoreServerProgress(userId, dayId, deviceId, saved)
    }

    private suspend fun restoreServerProgress(
        userId: String,
        dayId: Long,
        deviceId: String,
        serverProgress: GameProgressResponse
    ): GameSyncResult {
        val progress = SavedGameProgress(
            guesses = serverProgress.guesses.toGuessStates(
                dailyWord = getDailyWord(dayId),
            ),
            status = GameStatus.valueOf(serverProgress.status),
            revision = serverProgress.revision,
            originDeviceId = serverProgress.originDeviceId,
            syncedGuesses = serverProgress.guesses,
            readOnly = serverProgress.readOnly,
        )

        // Clear conflicting local guesses before restoring.
        if (serverProgress.originDeviceId != deviceId) {
            localDataSource.clearProgress(userId, dayId)
        }

        localDataSource.saveProgress(userId, dayId, progress)

        return if (serverProgress.readOnly) {
            GameSyncResult.ReadOnly(progress)
        } else {
            GameSyncResult.Success(progress)
        }
    }

}