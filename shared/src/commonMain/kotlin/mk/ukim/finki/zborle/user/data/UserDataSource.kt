package mk.ukim.finki.zborle.user.data

import mk.ukim.finki.zborle.user.data.models.UserRequest

/**
 * Data source interface for user-related backend operations.
 */
interface UserDataSource {

    /**
     * Sends a request to create a user profile in the backend.
     *
     * @param request Request containing the user's profile information.
     */
    suspend fun createUser(request: UserRequest)
}