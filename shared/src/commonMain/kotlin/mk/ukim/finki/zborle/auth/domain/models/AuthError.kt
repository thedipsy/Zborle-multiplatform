package mk.ukim.finki.zborle.auth.domain.models

import mk.ukim.finki.zborle.core.domain.models.Error
import org.jetbrains.compose.resources.StringResource

/**
 * Represents authentication errors.
 *
 * @property errorMessage The string resource describing the authentication error.
 */
sealed interface AuthError : Error {

    override val errorMessage: StringResource

    /**
     * Indicates a network connection failure.
     */
    data class NoConnection(override val errorMessage: StringResource) : AuthError

    /**
     * Indicates that the provided password does not meet security requirements.
     */
    data class WeakPassword(override val errorMessage: StringResource) : AuthError

    /**
     * Indicates that the provided authentication credentials are invalid.
     */
    data class InvalidCredentials(override val errorMessage: StringResource) : AuthError

    /**
     * Indicates that an account already exists with the provided credentials.
     */
    data class UserAlreadyExists(override val errorMessage: StringResource) : AuthError

    /**
     * Represents an unrecognized authentication error.
     */
    data class Unknown(override val errorMessage: StringResource) : AuthError
}