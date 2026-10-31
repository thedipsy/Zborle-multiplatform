package mk.ukim.finki.zborle.core.presentation

import androidx.compose.runtime.Composable
import org.jetbrains.compose.resources.StringResource
import org.jetbrains.compose.resources.stringResource

/**
 * Represents text that can be displayed in the UI.
 */
sealed interface UiText {

    /**
     * Represents a string provided directly.
     *
     * @property value The text to display.
     */
    data class DynamicString(val value: String) : UiText

    /**
     * Represents a localized string resource with optional formatting arguments.
     *
     * @property id The identifier of the string resource.
     * @property args The arguments used to format the localized string.
     */
    class StringResourceId(
        val id: StringResource,
        val args: Array<Any> = arrayOf(),
    ) : UiText

    /**
     * Resolves this text into a string using the current composition's
     * localization configuration.
     *
     * @return The resolved string.
     */
    @Composable
    fun asString(): String =
        when (this) {
            is DynamicString -> value
            is StringResourceId -> stringResource(resource = id, formatArgs = args)
        }
}