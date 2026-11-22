package mk.ukim.finki.zborle.user.data

import mk.ukim.finki.zborle.user.data.models.UserRequest
import mk.ukim.finki.zborle.user.data.models.UserResponse
import mk.ukim.finki.zborle.user.domain.UserRepository

class UserDefaultRepository(
    private val dataSource: UserDataSource,
) : UserRepository {


    override suspend fun getUser(): UserResponse =
        dataSource.getUser()

    override suspend fun createUser(displayName: String) {
        val request = UserRequest(displayName = displayName)
        dataSource.createUser(request)
    }
}