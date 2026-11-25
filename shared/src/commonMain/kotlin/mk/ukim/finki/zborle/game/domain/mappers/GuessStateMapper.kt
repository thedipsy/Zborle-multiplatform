package mk.ukim.finki.zborle.game.domain.mappers

import mk.ukim.finki.zborle.game.domain.GuessEvaluator
import mk.ukim.finki.zborle.game.domain.models.GuessState

fun List<GuessState>.toWords(): List<String> =
    map { it.word }

fun List<String>.toGuessStates(
    dailyWord: String,
): List<GuessState> =
    map { word ->
        GuessEvaluator.evaluate(
            guess = word,
            answer = dailyWord,
        )
    }