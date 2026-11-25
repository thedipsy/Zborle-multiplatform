package mk.ukim.finki.zborle.statistics.domain.model

data class PlayerStatistics(
    val gamesPlayed: String,
    val gamesWon: String,
    val winPercentage: String,
    val currentStreak: String,
    val maxStreak: String,
    val guessDistribution: Map<String, Int>
)