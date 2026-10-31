package mk.ukim.finki.zborle.core.domain.models

/**
 * Represents the outcome of an operation.
 *
 * @param T The type of data returned on success.
 */
sealed interface Outcome<out T> {

    /**
     * Represents a successful operation.
     *
     * @property data The data returned by the operation.
     */
    data class Success<T>(val data: T) : Outcome<T>

    /**
     * Represents a failed operation.
     *
     * @property error The resolved error.
     */
    data class Failure(val error: Error) : Outcome<Nothing>
}