package mk.ukim.finki.zborle.user.domain

/**
 * Repository interface for managing user data through the backend.
 */
interface UserRepository {

    /**
     * Creates a user profile in the backend.
     *
     * @param displayName Display name of the user.
     */
    suspend fun createUser(displayName: String)
}