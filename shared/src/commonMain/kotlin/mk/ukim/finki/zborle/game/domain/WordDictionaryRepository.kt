package mk.ukim.finki.zborle.game.domain

/**
 * Defines a repository for retrieving daily game words
 * and validating words against the dictionary.
 */
interface WordDictionaryRepository {

    /**
     * Retrieves the word assigned to the current day.
     *
     * @return The daily word.
     */
    suspend fun getDailyWord(): String

    /**
     * Checks whether a word exists in the dictionary.
     *
     * @param word The word to validate.
     * @return `true` if the word exists, `false` otherwise.
     */
    suspend fun isValidWord(word: String): Boolean
}