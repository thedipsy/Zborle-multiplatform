package mk.ukim.finki.zborle.auth.domain

import mk.ukim.finki.zborle.auth.domain.mappers.AuthErrorMapper
import mk.ukim.finki.zborle.core.data.utils.safeCall
import mk.ukim.finki.zborle.core.domain.models.Outcome
import mk.ukim.finki.zborle.core.domain.models.Result

/**
 * Authenticates an existing user using email and password.
 *
 * @param authRepository Repository responsible for authentication operations.
 * @param errorMapper Maps authentication exceptions to domain-specific errors.
 */
class SignInWithEmailUseCase(
    private val authRepository: AuthRepository,
    private val errorMapper: AuthErrorMapper,
) {

    /**
     * Signs in a user with email and password.
     *
     * @param email User's email address.
     * @param password User's password.
     */
    suspend operator fun invoke(email: String, password: String) =
        safeCall {
            authRepository.signInWithEmail(
                email = email.trim(),
                password = password
            )
        }.let { result ->
            when (result) {
                is Result.Success -> Outcome.Success(data = result.data)
                is Result.Error -> Outcome.Failure(error = errorMapper.fromException(result.exception))
            }
        }
}