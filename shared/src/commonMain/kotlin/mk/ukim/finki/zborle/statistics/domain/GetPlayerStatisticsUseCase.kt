package mk.ukim.finki.zborle.statistics.domain

import mk.ukim.finki.zborle.core.data.mappers.GeneralErrorMapper
import mk.ukim.finki.zborle.core.data.utils.safeCall
import mk.ukim.finki.zborle.core.domain.models.Outcome
import mk.ukim.finki.zborle.core.domain.models.Result

class GetPlayerStatisticsUseCase(
    private val repository: StatisticsRepository,
    private val generalErrorMapper: GeneralErrorMapper,
) {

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