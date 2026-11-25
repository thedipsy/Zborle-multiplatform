package mk.ukim.finki.zborle.user.domain

import mk.ukim.finki.zborle.auth.domain.models.AuthUser
import mk.ukim.finki.zborle.core.data.mappers.GeneralErrorMapper
import mk.ukim.finki.zborle.core.data.utils.safeCall
import mk.ukim.finki.zborle.core.domain.models.Outcome
import mk.ukim.finki.zborle.core.domain.models.Result

class CreateUserUseCase(
    private val repository: UserRepository,
    private val errorMapper: GeneralErrorMapper,
) {

    suspend operator fun invoke(user: AuthUser) =
        safeCall {
            val displayName = user.displayName?.takeIf { it.isNotEmpty() }
                ?: user.email?.takeIf { it.isNotEmpty() }

            requireNotNull(displayName) { "User email cannot be blank." }

            repository.createUser(displayName = displayName)
        }.let { result ->
            when (result) {
                is Result.Success -> Outcome.Success(Unit)
                is Result.Error -> Outcome.Failure(error = errorMapper.fromException(result.exception))
            }
        }
}