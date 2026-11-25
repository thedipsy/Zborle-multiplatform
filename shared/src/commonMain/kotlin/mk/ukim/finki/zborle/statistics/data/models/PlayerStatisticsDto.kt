package mk.ukim.finki.zborle.statistics.data.models

import kotlinx.serialization.Serializable

@Serializable
data class PlayerStatisticsDto(
    val gamesPlayed: Int,
    val gamesWon: Int,
    val winPercentage: Double,
    val currentStreak: Int,
    val maxStreak: Int,
    val guessDistribution: Map<String, Int>
)