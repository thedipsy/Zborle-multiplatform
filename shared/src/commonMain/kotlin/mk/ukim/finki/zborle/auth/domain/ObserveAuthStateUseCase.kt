package mk.ukim.finki.zborle.auth.domain


import kotlinx.coroutines.flow.Flow
import mk.ukim.finki.zborle.auth.domain.models.AuthUser

/**
 * Observes changes to the currently authenticated USER.
 */
class ObserveAuthStateUseCase(private val authRepository: AuthRepository) {

    operator fun invoke(): Flow<AuthUser?> =
        authRepository.currentUser

}