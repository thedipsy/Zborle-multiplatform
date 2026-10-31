package mk.ukim.finki.zborle.auth.domain

import mk.ukim.finki.zborle.auth.domain.mappers.AuthErrorMapper
import mk.ukim.finki.zborle.core.data.utils.safeCall
import mk.ukim.finki.zborle.core.domain.models.Outcome
import mk.ukim.finki.zborle.core.domain.models.Result

/**
 * Registers a new user using email and password.
 *
 * @param authRepository Repository responsible for authentication operations.
 */
class RegisterWithEmailUseCase(
    private val authRepository: AuthRepository,
    private val errorMapper: AuthErrorMapper,
) {

    /**
     * Registers a user after trimming whitespace from the email address.
     *
     * @param email User's email address.
     * @param password User's password.
     */
    suspend operator fun invoke(email: String, password: String) =
        safeCall {
            authRepository.registerWithEmail(email = email.trim(), password = password)
        }.let { result ->
            when (result) {
                is Result.Success<*> -> Outcome.Success(data = result.data)
                is Result.Error -> Outcome.Failure(error = errorMapper.fromException(result.exception))
            }
        }
}