package mk.ukim.finki.zborle.statistics.domain

import mk.ukim.finki.zborle.statistics.domain.model.PlayerStatistics

/**
 * Repository interface for retrieving player statistics.
 */
interface StatisticsRepository {

    /**
     * Retrieves statistics for the currently authenticated player.
     *
     * @return [PlayerStatistics] containing the player's statistics.
     */
    suspend fun getPlayerStatistics(): PlayerStatistics
}