package mk.ukim.finki.zborle.game.domain

import mk.ukim.finki.zborle.game.domain.models.GuessState
import mk.ukim.finki.zborle.game.domain.models.LetterResult
import mk.ukim.finki.zborle.game.domain.models.LetterStatus

object GuessEvaluator {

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