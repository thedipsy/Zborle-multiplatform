package mk.ukim.finki.zborle.game.domain

import mk.ukim.finki.zborle.game.domain.models.GuessState
import mk.ukim.finki.zborle.game.domain.models.LetterResult
import mk.ukim.finki.zborle.game.domain.models.LetterStatus

/**
 * Evaluates player guesses against the correct word.
 *
 * Determines the status of each letter using a two-pass evaluation
 * algorithm that correctly handles repeated letters.
 */
object GuessEvaluator {

    /**
     * Evaluates a guessed word against the correct answer.
     *
     * First identifies letters in their correct positions, then evaluates
     * remaining letters for partial matches while respecting their
     * available occurrences in the answer.
     *
     * @param guess Word submitted by the player.
     * @param answer Correct word for the daily game.
     * @return [GuessState] containing the guessed word and its evaluated letter results.
     * @throws IllegalArgumentException If the guess and answer have different lengths.
     */
    fun evaluate(
        guess: String,
        answer: String,
    ): GuessState {
        require(guess.length == answer.length)

        val statuses = MutableList(guess.length) {
            LetterStatus.NOT_CORRECT
        }

        val remainingLetters = mutableMapOf<Char, Int>()

        // First pass: correct positions.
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

        // Second pass: partially correct positions.
        for (index in guess.indices) {
            if (statuses[index] == LetterStatus.CORRECT) continue

            val letter = guess[index]
            val remaining = remainingLetters[letter] ?: 0

            if (remaining > 0) {
                statuses[index] = LetterStatus.PARTIALLY_CORRECT
                remainingLetters[letter] = remaining - 1
            }
        }

        return GuessState(
            word = guess,
            results = guess.mapIndexed { index, letter ->
                LetterResult(
                    letter = letter,
                    status = statuses[index],
                )
            },
        )
    }
}