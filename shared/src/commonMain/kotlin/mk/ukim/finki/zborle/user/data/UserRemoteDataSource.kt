package mk.ukim.finki.zborle.user.data

import io.ktor.client.HttpClient
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import mk.ukim.finki.zborle.core.data.network.ApiEndpoints
import mk.ukim.finki.zborle.user.data.models.UserRequest

/**
 * Remote implementation of [UserDataSource] using Ktor HTTP client.
 *
 * @param client HTTP client responsible for communicating with the backend.
 */
class UserRemoteDataSource(
    private val client: HttpClient,
) : UserDataSource {

    /**
     * Sends a POST request to create a user profile in the backend.
     *
     * @param request Request containing the user's profile information.
     */
    override suspend fun createUser(request: UserRequest) {
        client.post(ApiEndpoints.USER) {
            setBody(request)
        }
    }
}