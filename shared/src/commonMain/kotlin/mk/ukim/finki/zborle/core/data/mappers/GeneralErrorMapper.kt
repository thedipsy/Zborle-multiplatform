package mk.ukim.finki.zborle.core.data.mappers

import io.ktor.client.plugins.ClientRequestException
import io.ktor.client.plugins.HttpRequestTimeoutException
import io.ktor.client.plugins.ServerResponseException
import io.ktor.http.HttpStatusCode
import kotlinx.io.IOException
import mk.ukim.finki.zborle.core.domain.mappers.ErrorMapper
import mk.ukim.finki.zborle.core.domain.models.Error
import mk.ukim.finki.zborle.core.domain.models.GeneralError

class GeneralErrorMapper : ErrorMapper {

    override fun fromException(exception: Exception): Error =
        when (exception) {
            is HttpRequestTimeoutException -> GeneralError.TIMEOUT

            is ClientRequestException ->
                when (exception.response.status) {
                    HttpStatusCode.BadRequest -> GeneralError.BAD_REQUEST
                    HttpStatusCode.Unauthorized -> GeneralError.UNAUTHORIZED
                    HttpStatusCode.Forbidden -> GeneralError.FORBIDDEN
                    HttpStatusCode.NotFound -> GeneralError.NOT_FOUND
                    HttpStatusCode.Conflict -> GeneralError.CONFLICT
                    else -> GeneralError.UNKNOWN
                }

            is ServerResponseException -> GeneralError.SERVER_ERROR

            is IOException -> GeneralError.NO_CONNECTION

            is IllegalArgumentException -> GeneralError.BAD_REQUEST

            else -> GeneralError.UNKNOWN
        }
}
