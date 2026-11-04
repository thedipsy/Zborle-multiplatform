package mk.ukim.finki.zborle.game.data

import mk.ukim.finki.zborle.game.domain.StatisticsRepository

class StatisticsDefaultRepository : StatisticsRepository {

    override suspend fun getUserStatistics() {
        // TODO: Implement dummy statistics.
    }

}


data class CheckWordResponse(
    val userGuessResponse: List<UserGuessResponse>?,
    val message: String,
    val guesses: List<Guess>
)

data class UserGuessResponse(
    val letter: String,
    val answer: String,
)

data class Guess(
    val guess: String,
    val userGuessResponses: List<UserGuessResponse>
)