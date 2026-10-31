package mk.ukim.finki.zborle.game.presentation.uistate

import mk.ukim.finki.zborle.game.domain.models.GuessExamples
import mk.ukim.finki.zborle.game.domain.models.GuessState
import mk.ukim.finki.zborle.game.domain.models.LetterResult
import mk.ukim.finki.zborle.game.domain.models.LetterStatus

/**
 * Creates example guesses used to explain the letter evaluation rules.
 */
class CreateExamplesUseCase {

    /**
     * Returns example guesses with their corresponding letter statuses.
     *
     * @return A list of example guesses illustrating correct, partially correct,
     * and incorrect letter statuses.
     */
    operator fun invoke(): GuessExamples =
        listOf(
            GuessState(
                word = "ПИЛОТ",
                results = listOf(
                    'П' to LetterStatus.CORRECT,
                    'И' to LetterStatus.DEFAULT,
                    'Л' to LetterStatus.DEFAULT,
                    'О' to LetterStatus.DEFAULT,
                    'Т' to LetterStatus.DEFAULT
                ).toLetterResults()
            ),
            GuessState(
                word = "ЧОРБА",
                results = listOf(
                    'Ч' to LetterStatus.DEFAULT,
                    'О' to LetterStatus.DEFAULT,
                    'Р' to LetterStatus.PARTIALLY_CORRECT,
                    'Б' to LetterStatus.DEFAULT,
                    'А' to LetterStatus.DEFAULT
                ).toLetterResults()
            ),
            GuessState(
                word = "ШАПКА",
                results = listOf(
                    'Ш' to LetterStatus.DEFAULT,
                    'А' to LetterStatus.DEFAULT,
                    'П' to LetterStatus.DEFAULT,
                    'К' to LetterStatus.NOT_CORRECT,
                    'А' to LetterStatus.DEFAULT
                ).toLetterResults()
            )
        )

    private fun List<Pair<Char, LetterStatus>>.toLetterResults() =
        map { (letter, status) ->
            LetterResult(letter = letter, status = status)
        }
}