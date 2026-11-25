package mk.ukim.finki.zborle.game.data.local

import zborle.shared.generated.resources.Res

/**
 * Default implementation of [WordDictionaryLocalDataSource].
 */
class WordDictionaryDefaultLocalDataSource : WordDictionaryLocalDataSource {

    /**
     * Retrieves the available words from local storage.
     *
     * @return A list of non-empty words.
     */
    override suspend fun getWords(): List<String> =
        Res.readBytes(WORDS_FILE)
            .decodeToString()
            .lineSequence()
            .map(String::trim)
            .filter(String::isNotEmpty)
            .toList()

    companion object {
        private const val WORDS_FILE = "files/daily_words.txt"
    }
}

/**
 * Defines a local data source for retrieving daily game words.
 */
interface WordDictionaryLocalDataSource {

    /**
     * Retrieves the available words from local storage.
     *
     * @return A list of non-empty words.
     */
    suspend fun getWords(): List<String>
}