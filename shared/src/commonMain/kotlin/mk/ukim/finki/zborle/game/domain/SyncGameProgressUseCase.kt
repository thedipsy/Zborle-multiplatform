package mk.ukim.finki.zborle.game.domain

import mk.ukim.finki.zborle.core.data.mappers.GeneralErrorMapper
import mk.ukim.finki.zborle.core.data.utils.safeCall
import mk.ukim.finki.zborle.core.domain.models.Outcome
import mk.ukim.finki.zborle.core.domain.models.Result
import mk.ukim.finki.zborle.game.utils.getCurrentDayId

class SyncGameProgressUseCase(
    private val repository: GameProgressRepository,
    private val errorMapper: GeneralErrorMapper,
) {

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