package mk.ukim.finki.zborle.auth.domain


import kotlinx.coroutines.flow.Flow
import mk.ukim.finki.zborle.auth.domain.models.AuthUser

/**
 * Observes changes to the currently authenticated user.
 */
class ObserveAuthStateUseCase(private val authRepository: AuthRepository) {

    /**
     * Returns the current user and observes its updates.
     */
    operator fun invoke(): Flow<AuthUser?> = authRepository.currentUser

}