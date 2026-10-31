package mk.ukim.finki.zborle.core.data.utils

import mk.ukim.finki.zborle.core.domain.models.Result
import kotlin.coroutines.cancellation.CancellationException

/**
 * Executes an operation and wraps its outcome in an [Result].
 *
 * Returns a successful result if the operation completes, or error if exception is caught.
 *
 * @param T The type of data returned by the operation.
 * @param action The suspend function performing the operation.
 * @return An [Result] containing either the successful data or an error.
 */
suspend fun <T> safeCall(
    action: suspend () -> T
): Result<T> =
    try {
        Result.Success(action())
    } catch (e: CancellationException) {
        throw e
    } catch (e: Exception) {
        Result.Error(e)
    }