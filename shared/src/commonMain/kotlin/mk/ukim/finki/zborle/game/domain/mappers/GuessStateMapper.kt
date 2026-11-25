package mk.ukim.finki.zborle.game.domain.mappers

import mk.ukim.finki.zborle.game.domain.GuessEvaluator
import mk.ukim.finki.zborle.game.domain.models.GuessState

/**
 * Converts a list of guess states into their corresponding words.
 *
 * @return List of guessed words.
 */
fun List<GuessState>.toWords(): List<String> =
    map { it.word }

/**
 * Converts a list of guessed words into evaluated guess states.
 *
 * @param dailyWord Correct word for the daily game.
 * @return List of evaluated [GuessState] objects.
 */
fun List<String>.toGuessStates(
    dailyWord: String,
): List<GuessState> =
    map { word ->
        GuessEvaluator.evaluate(
            guess = word,
            answer = dailyWord,
        )
    }