package mk.ukim.finki.zborle.statistics.data.models

import kotlinx.serialization.Serializable

/**
 * Represents player statistics received from the backend.
 *
 * @property gamesPlayed Total number of games played.
 * @property gamesWon Total number of games won.
 * @property winPercentage Percentage of games won.
 * @property currentStreak Number of consecutive games currently won.
 * @property maxStreak Highest consecutive winning streak achieved.
 * @property guessDistribution Number of wins grouped by guess count.
 */
@Serializable
data class PlayerStatisticsDto(
    val gamesPlayed: Int,
    val gamesWon: Int,
    val winPercentage: Double,
    val currentStreak: Int,
    val maxStreak: Int,
    val guessDistribution: Map<String, Int>
)