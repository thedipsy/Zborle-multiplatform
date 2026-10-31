package mk.ukim.finki.zborle.game.presentation.composables

import mk.ukim.finki.zborle.game.domain.models.GameRules
import mk.ukim.finki.zborle.game.domain.models.GuessState
import mk.ukim.finki.zborle.game.domain.models.LetterResult
import mk.ukim.finki.zborle.game.domain.models.LetterStatus

private val MACEDONIAN_KEYBOARD = listOf(
    "Љ", "Њ", "Е", "Р", "Т", "S", "У", "И", "О", "П", "Ш", "Ѓ", "Ж",
    "А", "С", "Д", "Ф", "Г", "Х", "Ј", "К", "Л", "Ч", "Ќ",
    "З", "Џ", "Ц", "В", "Б", "Н", "М"
)

val letterInputStatePreview =
    LinkedHashMap(MACEDONIAN_KEYBOARD.associateWith { LetterStatus.DEFAULT }).toList()

private val guessStatePreview = GuessState(
    word = "ПИЛОТ",
    results = listOf(
        LetterResult('П', LetterStatus.CORRECT),
        LetterResult('И', LetterStatus.PARTIALLY_CORRECT),
        LetterResult('Л', LetterStatus.NOT_CORRECT),
        LetterResult('О', LetterStatus.NOT_CORRECT),
        LetterResult('Т', LetterStatus.CORRECT)
    )
)

private val emptyGuessStatePreview = GuessState(
    word = "",
    results = List(GameRules.WORD_LENGTH) {
        LetterResult(' ', LetterStatus.DEFAULT)
    },
)

val guessAttemptsPreview = buildList {
    add(guessStatePreview)
    repeat(5) {
        add(emptyGuessStatePreview)
    }
}