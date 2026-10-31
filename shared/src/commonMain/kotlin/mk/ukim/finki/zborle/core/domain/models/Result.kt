package mk.ukim.finki.zborle.core.domain.models

/**
 * Represents the outcome of an operation.
 *
 * @param T The type of data returned on success.
 */
sealed interface Result<out T> {

    /**
     * Represents a successful operation.
     *
     * @property data The data returned by the operation.
     */
    data class Success<T>(val data: T) : Result<T>

    /**
     * Represents a failed operation.
     *
     * @property exception The exception.
     */
    data class Error(val exception: Exception) : Result<Nothing>
}