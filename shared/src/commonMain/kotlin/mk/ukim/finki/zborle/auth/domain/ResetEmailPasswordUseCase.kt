package mk.ukim.finki.zborle.auth.domain

import mk.ukim.finki.zborle.auth.domain.mappers.AuthErrorMapper
import mk.ukim.finki.zborle.core.data.utils.safeCall
import mk.ukim.finki.zborle.core.domain.models.Outcome
import mk.ukim.finki.zborle.core.domain.models.Result

/**
 * Sends a password reset email to the specified address.
 *
 * @param authRepository Repository responsible for authentication operations.
 */
class ResetEmailPasswordUseCase(
    private val authRepository: AuthRepository,
    private val errorMapper: AuthErrorMapper,
) {

    /**
     * Requests a password reset after trimming whitespace from the email address.
     *
     * @param email Email address associated with the account.
     */
    suspend operator fun invoke(email: String) =
        safeCall {
            authRepository.sendPasswordResetEmail(email = email.trim())
        }.let { result ->
            when (result) {
                is Result.Success<*> -> Outcome.Success(data = result.data)
                is Result.Error -> Outcome.Failure(error = errorMapper.fromException(result.exception))
            }
        }
}
