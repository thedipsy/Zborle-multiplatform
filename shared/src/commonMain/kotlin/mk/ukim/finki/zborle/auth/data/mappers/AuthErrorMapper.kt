package mk.ukim.finki.zborle.auth.data.mappers

import dev.gitlive.firebase.FirebaseNetworkException
import dev.gitlive.firebase.auth.FirebaseAuthInvalidCredentialsException
import dev.gitlive.firebase.auth.FirebaseAuthUserCollisionException
import dev.gitlive.firebase.auth.FirebaseAuthWeakPasswordException
import mk.ukim.finki.zborle.auth.domain.mappers.AuthErrorMapper
import mk.ukim.finki.zborle.auth.domain.models.AuthError
import zborle.shared.generated.resources.Res
import zborle.shared.generated.resources.error_message
import zborle.shared.generated.resources.existing_user
import zborle.shared.generated.resources.invalid_credentials
import zborle.shared.generated.resources.no_connection
import zborle.shared.generated.resources.weak_password

/**
 * Maps Firebase authentication exceptions to application-specific [AuthError] types.
 */
class FirebaseAuthErrorMapper : AuthErrorMapper {

    /**
     * Converts an exception into the corresponding [AuthError].
     *
     * @param exception The exception thrown during an authentication operation.
     * @return The mapped authentication error with its associated string resource.
     */
    override fun fromException(exception: Exception): AuthError =
        when (exception) {
            is FirebaseNetworkException -> {
                AuthError.NoConnection(Res.string.no_connection)
            }

            is FirebaseAuthWeakPasswordException -> {
                AuthError.WeakPassword(Res.string.weak_password)
            }

            is FirebaseAuthInvalidCredentialsException -> {
                AuthError.InvalidCredentials(Res.string.invalid_credentials)
            }

            is FirebaseAuthUserCollisionException -> {
                AuthError.UserAlreadyExists(Res.string.existing_user)
            }

            else -> {
                AuthError.Unknown(Res.string.error_message)
            }
        }
}