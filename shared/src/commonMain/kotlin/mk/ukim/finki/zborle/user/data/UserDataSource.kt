package mk.ukim.finki.zborle.user.data

import mk.ukim.finki.zborle.user.data.models.UserRequest
import mk.ukim.finki.zborle.user.data.models.UserResponse

interface UserDataSource {
    suspend fun getUser(): UserResponse

    suspend fun createUser(request: UserRequest): UserResponse
}