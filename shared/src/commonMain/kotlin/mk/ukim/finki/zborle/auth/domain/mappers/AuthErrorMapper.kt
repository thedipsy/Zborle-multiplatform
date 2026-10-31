package mk.ukim.finki.zborle.auth.domain.mappers

import mk.ukim.finki.zborle.auth.domain.models.AuthError

/**
 * Maps authentication exceptions to domain-specific errors.
 */
interface AuthErrorMapper {

    /**
     * Converts an exception into an authentication error.
     *
     * @param exception The exception to map.
     * @return The corresponding authentication error.
     */
    fun fromException(exception: Exception): AuthError
}