package mk.ukim.finki.zborle.statistics.domain

import mk.ukim.finki.zborle.core.data.utils.safeCall
import mk.ukim.finki.zborle.core.domain.mappers.ErrorMapper
import mk.ukim.finki.zborle.core.domain.models.Outcome
import mk.ukim.finki.zborle.core.domain.models.Result

/**
 * Retrieves player statistics and handles potential errors.
 *
 * @param repository Repository responsible for retrieving player statistics.
 * @param generalErrorMapper Maps exceptions to domain-specific errors.
 */
class GetPlayerStatisticsUseCase(
    private val repository: StatisticsRepository,
    private val generalErrorMapper: ErrorMapper,
) {

    /**
     * Retrieves statistics for the currently authenticated player.
     *
     * @return An [Outcome] containing the player's statistics on success
     * or a mapped error on failure.
     */
    suspend operator fun invoke() =
        safeCall {
            repository.getPlayerStatistics()
        }.let { result ->
            when (result) {
                is Result.Success -> Outcome.Success(result.data)
                is Result.Error -> Outcome.Failure(generalErrorMapper.fromException(result.exception))
            }
        }
}