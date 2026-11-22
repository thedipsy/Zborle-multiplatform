package mk.ukim.finki.zborle.core.domain.mappers

import mk.ukim.finki.zborle.core.domain.models.Error

/**
 * Maps exceptions to domain-specific errors.
 */
interface ErrorMapper {

    /**
     * Converts an exception into an authentication error.
     *
     * @param exception The exception to map.
     * @return The corresponding error.
     */
    fun fromException(exception: Exception): Error
}