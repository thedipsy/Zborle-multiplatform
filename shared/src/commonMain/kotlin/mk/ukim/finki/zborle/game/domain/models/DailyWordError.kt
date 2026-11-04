package mk.ukim.finki.zborle.game.domain.models

import mk.ukim.finki.zborle.core.domain.models.Error
import org.jetbrains.compose.resources.StringResource

sealed interface DailyWordError : Error{
    data class WordsUnavailable(override val errorMessage: StringResource) : DailyWordError
    data class InvalidWordList(override val errorMessage: StringResource) : DailyWordError
    data class Unknown(override val errorMessage: StringResource) : DailyWordError
}