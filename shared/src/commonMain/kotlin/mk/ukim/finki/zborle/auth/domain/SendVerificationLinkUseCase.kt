package mk.ukim.finki.zborle.auth.domain

import mk.ukim.finki.zborle.auth.domain.mappers.AuthErrorMapper
import mk.ukim.finki.zborle.core.data.utils.safeCall
import mk.ukim.finki.zborle.core.domain.models.Outcome
import mk.ukim.finki.zborle.core.domain.models.Result

/**
 * Sends an email verification message to the currently authenticated USER.
 *
 * @param authRepository Repository responsible for authentication operations.
 */
class SendEmailVerificationUseCase(
    private val authRepository: AuthRepository,
    private val errorMapper: AuthErrorMapper,
) {

    /**
     * Requests a verification email for the current USER.
     */
    suspend operator fun invoke() =
        safeCall {
            authRepository.sendEmailVerification()
        }.let { result ->
            when (result) {
                is Result.Success<*> -> Outcome.Success(data = result.data)
                is Result.Error -> Outcome.Failure(error = errorMapper.fromException(result.exception))
            }
        }
}
