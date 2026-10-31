package mk.ukim.finki.zborle.game.domain.models

data class CurrentGuessState(
    val word: String = "",
) {
    val isComplete: Boolean
        get() = word.length == GameRules.WORD_LENGTH
}