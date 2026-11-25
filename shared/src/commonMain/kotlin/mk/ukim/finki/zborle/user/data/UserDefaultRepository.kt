package mk.ukim.finki.zborle.user.data

import mk.ukim.finki.zborle.user.data.models.UserRequest
import mk.ukim.finki.zborle.user.domain.UserRepository

/**
 * Default implementation of [UserRepository] for managing user data.
 *
 * @param dataSource Data source responsible for user-related backend operations.
 */
class UserDefaultRepository(
    private val dataSource: UserDataSource,
) : UserRepository {

    /**
     * Creates a user profile in the backend.
     *
     * @param displayName Display name of the user.
     */
    override suspend fun createUser(displayName: String) {
        val request = UserRequest(displayName = displayName)
        dataSource.createUser(request)
    }
}