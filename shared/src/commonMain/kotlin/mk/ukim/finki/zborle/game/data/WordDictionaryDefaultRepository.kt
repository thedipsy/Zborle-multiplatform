import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime
import mk.ukim.finki.zborle.game.data.local.WordDictionaryLocalDataSource
import mk.ukim.finki.zborle.game.domain.WordDictionaryRepository
import mk.ukim.finki.zborle.game.utils.deterministicShuffle
import kotlin.time.Clock

/**
 * Default implementation of [WordDictionaryRepository].
 *
 * Provides a deterministic daily word based on the current UTC date
 * and validates words against a locally stored dictionary.
 *
 * Dictionary words are normalized and cached in memory to avoid
 * repeated reads from the local data source.
 *
 * @property dataSource Local data source used to retrieve dictionary words.
 */
class WordDictionaryDefaultRepository(
    private val dataSource: WordDictionaryLocalDataSource,
) : WordDictionaryRepository {

    private var cachedWords: Set<String>? = null

    /**
     * Retrieves the word assigned to the current UTC date.
     *
     * Uses a fixed shuffle seed and the number of days since the Unix epoch
     * to ensure all users receive the same word on the same day.
     *
     * @return The daily word.
     */
    override suspend fun getDailyWord(): String {
        val words = getWords()
            .distinct()
            .sorted()
            .deterministicShuffle(seed = 123456789L)

        val today = Clock.System.now()
            .toLocalDateTime(TimeZone.UTC)
            .date

        val dayIndex = today.toEpochDays()
        val wordIndex = dayIndex.mod(words.size)

        return words[wordIndex]
    }

    /**
     * Checks whether a word exists in the local dictionary.
     *
     * @param word The word to validate.
     * @return `true` if the word exists, `false` otherwise.
     */
    override suspend fun isValidWord(word: String): Boolean {
        val words = cachedWords ?: dataSource.getWords()
            .map { it.trim().uppercase() }
            .toSet()
            .also { cachedWords = it }

        return words.contains(word)
    }

    /**
     * Retrieves the normalized dictionary words, using the cached
     * collection when available.
     *
     * @return A set of unique, non-empty uppercase words.
     */
    private suspend fun getWords(): Set<String> {
        cachedWords?.let { return it }

        return dataSource.getWords()
            .map { it.trim().uppercase() }
            .filter { it.isNotEmpty() }
            .toSet()
            .also { cachedWords = it }
    }
}