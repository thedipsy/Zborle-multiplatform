package mk.ukim.finki.zborle.core.domain.models

import org.jetbrains.compose.resources.StringResource

/**
 * Represents an error with a localized message.
 *
 * @property errorMessage String resource describing the error.
 */
interface Error {
    val errorMessage: StringResource
}