package mk.ukim.finki.zborle.auth.domain

import mk.ukim.finki.zborle.auth.domain.mappers.AuthErrorMapper
import mk.ukim.finki.zborle.core.data.utils.safeCall
import mk.ukim.finki.zborle.core.domain.models.Outcome
import mk.ukim.finki.zborle.core.domain.models.Result

/**
 * Authenticates a USER using Google credentials.
 *
 * @param authRepository Repository responsible for authentication operations.
 * @param errorMapper Maps authentication exceptions to domain-specific errors.
 */
class SignInWithGoogleUseCase(
    private val authRepository: AuthRepository,
    private val errorMapper: AuthErrorMapper,
) {

    /**
     * Signs in a USER with the provided Google authentication tokens.
     *
     * @param idToken Google ID token.
     * @param accessToken Optional Google access token.
     */
    suspend operator fun invoke(idToken: String, accessToken: String? = null) =
        safeCall {
            authRepository.signInWithGoogle(
                idToken = idToken,
                accessToken = accessToken,
            )
        }.let { result ->
            when (result) {
                is Result.Success -> Outcome.Success(data = result.data)
                is Result.Error -> Outcome.Failure(error = errorMapper.fromException(result.exception))
            }
        }
}
