package mk.ukim.finki.zborle.game.domain

import mk.ukim.finki.zborle.game.domain.models.GuessState
import mk.ukim.finki.zborle.game.domain.models.LetterResult
import mk.ukim.finki.zborle.game.domain.models.LetterStatus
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

    /**
     * Validates and evaluates the submitted guess.
     *
     * @param guess The word submitted by the USER.
     * @param previousGuesses List of previously submitted words.
     * @return [CheckWordResult.Success] containing the evaluated guess,
     * or a [CheckWordResult.Error] if the guess is invalid.
     */
    suspend operator fun invoke(
        guess: String,
        previousGuesses: List<String>,
    ): CheckWordResult {
        if (previousGuesses.contains(guess)) {
            return CheckWordResult.Error.AlreadyGuessed
        }
        if (!repository.isValidWord(guess)) {
            return CheckWordResult.Error.WordNotFound
        }

        val answer = repository.getDailyWord()

        if (!repository.isValidWord(guess)) {
            return CheckWordResult.Error.WordNotFound
        }

        val statuses = MutableList(guess.length) { LetterStatus.NOT_CORRECT }
        val remainingLetters = mutableMapOf<Char, Int>()

        // First pass: correct positions
        for (index in guess.indices) {
            val letter = guess[index]
            val answerLetter = answer[index]

            if (letter == answerLetter) {
                statuses[index] = LetterStatus.CORRECT
            } else {
                remainingLetters[answerLetter] =
                    (remainingLetters[answerLetter] ?: 0) + 1
            }
        }

        // Second pass: partially correct positions
        for (index in guess.indices) {
            if (statuses[index] == LetterStatus.CORRECT) continue

            val letter = guess[index]
            val remaining = remainingLetters[letter] ?: 0

            if (remaining > 0) {
                statuses[index] = LetterStatus.PARTIALLY_CORRECT
                remainingLetters[letter] = remaining - 1
            }
        }

        return CheckWordResult.Success(
            GuessState(
                word = guess,
                results = guess.mapIndexed { index, letter ->
                    LetterResult(
                        letter = letter,
                        status = statuses[index],
                    )
                },
            )
        )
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