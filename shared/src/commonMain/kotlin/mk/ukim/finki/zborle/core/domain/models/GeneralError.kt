package mk.ukim.finki.zborle.core.domain.models

import org.jetbrains.compose.resources.StringResource
import zborle.shared.generated.resources.Res
import zborle.shared.generated.resources.bad_request
import zborle.shared.generated.resources.conflict
import zborle.shared.generated.resources.forbidden
import zborle.shared.generated.resources.no_connection
import zborle.shared.generated.resources.not_found
import zborle.shared.generated.resources.request_timeout
import zborle.shared.generated.resources.server_error
import zborle.shared.generated.resources.unauthorized
import zborle.shared.generated.resources.unknown_error

/**
 * Represents general errors that can occur during network and API operations.
 *
 * @property errorMessage Localized string resource describing the error.
 */
enum class GeneralError(
    override val errorMessage: StringResource,
) : Error {
    NO_CONNECTION(Res.string.no_connection),
    TIMEOUT(Res.string.request_timeout),
    UNAUTHORIZED(Res.string.unauthorized),
    FORBIDDEN(Res.string.forbidden),
    NOT_FOUND(Res.string.not_found),
    BAD_REQUEST(Res.string.bad_request),
    CONFLICT(Res.string.conflict),
    SERVER_ERROR(Res.string.server_error),
    UNKNOWN(Res.string.unknown_error),
}