package mk.ukim.finki.zborle.game.domain

import mk.ukim.finki.zborle.game.domain.models.GuessState
import org.jetbrains.compose.resources.StringResource
import zborle.shared.generated.resources.Res
import zborle.shared.generated.resources.duplicate_word
import zborle.shared.generated.resources.not_existing_word

/**
 * Use case for validating and evaluating a submitted word guess.
 *
 * @property repository Repository used to validate words and retrieve the daily word.
 */
class SubmitGuessUseCase(
    private val repository: WordDictionaryRepository,
) {

    suspend operator fun invoke(
        guess: String,
        previousGuesses: List<String>,
    ): CheckWordResult =
        when {
            previousGuesses.contains(guess) -> CheckWordResult.Error.AlreadyGuessed

            !repository.isValidWord(guess) -> CheckWordResult.Error.WordNotFound

            else -> {
                val answer = repository.getDailyWord()
                val evaluatedGame = GuessEvaluator.evaluate(
                    guess = guess,
                    answer = answer,
                )
                CheckWordResult.Success(evaluatedGame)
            }
        }
}

/**
 * Represents the result of submitting a word guess.
 *
 * Contains either the evaluated guess or an error describing
 * why the submitted word was rejected.
 */
sealed interface CheckWordResult {

    /**
     * Represents a successfully validated and evaluated guess.
     *
     * @property guess The submitted word with its evaluated letter statuses.
     */
    data class Success(val guess: GuessState) : CheckWordResult

    /**
     * Represents an unsuccessful guess submission.
     *
     * @property errorMessage Localized message describing the error.
     */
    sealed class Error(val errorMessage: StringResource) : CheckWordResult {
        /**
         * Indicates that the submitted word does not exist in the dictionary.
         */
        data object WordNotFound : Error(errorMessage = Res.string.not_existing_word)

        /**
         * Indicates that the submitted word has already been guessed.
         */
        data object AlreadyGuessed : Error(errorMessage = Res.string.duplicate_word)
    }

}