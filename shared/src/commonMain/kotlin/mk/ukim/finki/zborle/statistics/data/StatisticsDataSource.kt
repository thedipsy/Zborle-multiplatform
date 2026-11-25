package mk.ukim.finki.zborle.statistics.data

import mk.ukim.finki.zborle.statistics.data.models.PlayerStatisticsDto

/**
 * Data source interface for retrieving player statistics from the backend.
 */
interface StatisticsDataSource {

    /**
     * Retrieves statistics for the currently authenticated player.
     *
     * @return [PlayerStatisticsDto] containing the player's statistics.
     */
    suspend fun getStatistics(): PlayerStatisticsDto
}