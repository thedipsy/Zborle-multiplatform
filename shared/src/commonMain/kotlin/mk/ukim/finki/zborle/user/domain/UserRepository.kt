package mk.ukim.finki.zborle.user.domain

import mk.ukim.finki.zborle.user.data.models.UserResponse

interface UserRepository {

    suspend fun getUser(): UserResponse

    suspend fun createUser(displayName: String)
}