package mk.ukim.finki.zborle.game.domain

import mk.ukim.finki.zborle.core.data.utils.safeCall
import mk.ukim.finki.zborle.core.domain.mappers.ErrorMapper
import mk.ukim.finki.zborle.core.domain.models.Outcome
import mk.ukim.finki.zborle.core.domain.models.Result
import mk.ukim.finki.zborle.game.utils.getCurrentDayId

/**
 * Synchronizes the user's current daily game progress with the backend.
 *
 * @param repository Repository responsible for game progress synchronization.
 * @param errorMapper Maps exceptions to domain-specific errors.
 */
class SyncGameProgressUseCase(
    private val repository: GameProgressRepository,
    private val errorMapper: ErrorMapper,
) {

    /**
     * Synchronizes game progress for the specified user and current game day.
     *
     * @param userId Unique identifier of the user.
     * @return An [Outcome] containing the synchronization result on success
     * or a mapped error on failure.
     */
    suspend operator fun invoke(userId: String) =
        safeCall {
            repository.syncProgress(userId = userId, dayId = getCurrentDayId())
        }.let { result ->
            when (result) {
                is Result.Success -> Outcome.Success(result.data)
                is Result.Error -> Outcome.Failure(errorMapper.fromException(result.exception))
            }
        }
}