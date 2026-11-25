package mk.ukim.finki.zborle.statistics.domain.model

/**
 * Represents formatted player statistics for display in the UI.
 *
 * @property gamesPlayed Total number of games played.
 * @property gamesWon Total number of games won.
 * @property winPercentage Win percentage formatted with a percentage symbol.
 * @property currentStreak Current number of consecutive wins.
 * @property maxStreak Highest consecutive winning streak achieved.
 * @property guessDistribution Number of wins grouped by guess count.
 */
data class PlayerStatistics(
    val gamesPlayed: String,
    val gamesWon: String,
    val winPercentage: String,
    val currentStreak: String,
    val maxStreak: String,
    val guessDistribution: Map<String, Int>
)