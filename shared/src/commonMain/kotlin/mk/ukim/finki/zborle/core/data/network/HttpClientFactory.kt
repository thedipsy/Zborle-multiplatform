package mk.ukim.finki.zborle.core.data.network

import io.ktor.client.HttpClient
import io.ktor.client.plugins.api.createClientPlugin
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.http.ContentType
import io.ktor.http.HttpHeaders
import io.ktor.http.contentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import mk.ukim.finki.zborle.auth.domain.AuthRepository

object HttpClientFactory {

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
                println("ANDROID TOKEN HASH: ${token?.hashCode()}")
                token?.let {
                    request.headers[HttpHeaders.Authorization] = "Bearer $token"
                }
            }
        })

        defaultRequest {
            url(baseUrl)
            contentType(ContentType.Application.Json)
        }
    }
}
