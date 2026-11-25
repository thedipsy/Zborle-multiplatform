package mk.ukim.finki.zborle.auth.domain

import mk.ukim.finki.zborle.auth.domain.mappers.AuthErrorMapper
import mk.ukim.finki.zborle.core.data.utils.safeCall
import mk.ukim.finki.zborle.core.domain.models.Outcome
import mk.ukim.finki.zborle.core.domain.models.Result

/**
 * Refreshes the email verification status of the currently authenticated USER.
 *
 * @param authRepository Repository responsible for authentication operations.
 * @param errorMapper Maps authentication exceptions to domain-specific errors.
 */
class VerifyEmailUseCase(
    private val authRepository: AuthRepository,
    private val errorMapper: AuthErrorMapper,
) {

    /**
     * Checks whether the current USER's email address has been verified.
     */
    suspend operator fun invoke() =
        safeCall {
            authRepository.verifyEmail()
        }.let { result ->
            when (result) {
                is Result.Success -> Outcome.Success(data = result.data)
                is Result.Error -> Outcome.Failure(error = errorMapper.fromException(result.exception))
            }
        }
}
