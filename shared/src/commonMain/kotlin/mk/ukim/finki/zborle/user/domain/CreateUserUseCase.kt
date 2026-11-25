package mk.ukim.finki.zborle.user.domain

import mk.ukim.finki.zborle.auth.domain.models.AuthUser
import mk.ukim.finki.zborle.core.data.utils.safeCall
import mk.ukim.finki.zborle.core.domain.mappers.ErrorMapper
import mk.ukim.finki.zborle.core.domain.models.Outcome
import mk.ukim.finki.zborle.core.domain.models.Result

/**
 * Creates a user profile in the backend using Firebase authentication data.
 *
 * @param repository Repository responsible for user operations.
 * @param errorMapper Maps exceptions to domain-specific errors.
 */
class CreateUserUseCase(
    private val repository: UserRepository,
    private val errorMapper: ErrorMapper,
) {

    /**
     * Creates a user profile using the provided authentication data.
     *
     * @param user Authenticated user containing profile information.
     * @return An [Outcome] indicating success or a mapped failure.
     */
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