package mk.ukim.finki.zborle.game.domain

/**
 * Use case for starting a daily game.
 *
 * Retrieves the word assigned to the current day
 * from the dictionary repository.
 *
 * @property repository Repository used to retrieve the daily word.
 */
class StartGameUseCase(
    private val repository: WordDictionaryRepository,
) {

    /**
     * Retrieves the word for the current daily game.
     *
     * @return The daily word.
     */
    suspend operator fun invoke(): String {
        return repository.getDailyWord()
    }
}