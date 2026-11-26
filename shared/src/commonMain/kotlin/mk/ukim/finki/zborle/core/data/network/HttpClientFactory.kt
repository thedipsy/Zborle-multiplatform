package mk.ukim.finki.zborle.core.data.network

import io.ktor.client.HttpClient
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.api.createClientPlugin
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.http.ContentType
import io.ktor.http.HttpHeaders
import io.ktor.http.contentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import mk.ukim.finki.zborle.auth.domain.AuthRepository

/**
 * Factory responsible for creating and configuring an HTTP client.
 */
object HttpClientFactory {

    /**
     * Creates a configured Ktor HTTP client.
     *
     * @param baseUrl Base URL for API requests.
     * @param authRepository Repository used to retrieve the Firebase ID token.
     * @return An HTTP client configured for authenticated JSON requests.
     */
    fun create(
        baseUrl: String,
        authRepository: AuthRepository,
    ): HttpClient = HttpClient {

        expectSuccess = true

        install(ContentNegotiation) {
            json(Json { ignoreUnknownKeys = true })
        }

        install(createClientPlugin("FirebaseAuthentication") {
            onRequest { request, _ ->
                val token = authRepository.getIdToken()
                token?.let {
                    request.headers[HttpHeaders.Authorization] = "Bearer $token"
                }
            }
        })

        install(HttpTimeout) {
            connectTimeoutMillis = 2_000
            requestTimeoutMillis = 5_000
            socketTimeoutMillis = 5_000
        }

        defaultRequest {
            url(baseUrl)
            contentType(ContentType.Application.Json)
        }
    }
}
