package mk.ukim.finki.zborle.game.data.remote

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.ClientRequestException
import io.ktor.client.request.get
import io.ktor.client.request.header
import io.ktor.client.request.put
import io.ktor.client.request.setBody
import io.ktor.http.HttpStatusCode
import mk.ukim.finki.zborle.core.data.network.ApiEndpoints
import mk.ukim.finki.zborle.game.data.models.GameProgressRequest
import mk.ukim.finki.zborle.game.data.models.GameProgressResponse

class GameProgressRemoteDataSource(
    private val client: HttpClient,
) {

    suspend fun getProgress(
        date: String,
        deviceId: String,
    ): GameProgressResponse? =
        try {
            client.get("${ApiEndpoints.GAME}$date") {
                header(DEVICE_ID_HEADER, deviceId)
            }.body()
        } catch (e: ClientRequestException) {
            if (e.response.status == HttpStatusCode.NotFound) {
                null
            } else {
                throw e
            }
        }

    suspend fun syncProgress(
        date: String,
        request: GameProgressRequest,
    ): GameProgressResponse =
        client.put("${ApiEndpoints.GAME}$date") {
            setBody(request)
        }.body()


    companion object {
        private const val DEVICE_ID_HEADER = "X-Device-Id"
    }
}