package mk.ukim.finki.zborle.auth.presentation.uiState

import org.jetbrains.compose.resources.StringResource

/**
 * Represents the state of a text input field.
 *
 * @property text Current input value.
 * @property inlineErrorMessage Optional validation error displayed below the field.
 */
data class TextField(
    val text: String,
    val inlineErrorMessage: StringResource? = null,
) {

    companion object {

        /**
         * Creates an empty text field without a validation error.
         *
         * @return A [TextField] with an empty value.
         */
        fun empty() = TextField("")
    }

    /**
     * Checks whether the field contains non-blank text and has no validation error.
     *
     * @return `true` if the field is non-blank and has no validation error.
     */
    fun isValid() = inlineErrorMessage == null && text.isNotBlank()
}
