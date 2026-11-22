package mk.ukim.finki.zborle.user.data

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import mk.ukim.finki.zborle.core.data.network.ApiEndpoints
import mk.ukim.finki.zborle.user.data.models.UserRequest
import mk.ukim.finki.zborle.user.data.models.UserResponse

class UserRemoteDataSource(
    private val client: HttpClient,
) : UserDataSource {

    override suspend fun getUser(): UserResponse =
        client.get(ApiEndpoints.USER).body()

    override suspend fun createUser(request: UserRequest): UserResponse =
        client.post(ApiEndpoints.USER) {
            setBody(request)
        }.body()

}