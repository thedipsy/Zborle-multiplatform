package mk.ukim.finki.zborle.statistics.domain

import mk.ukim.finki.zborle.statistics.domain.model.PlayerStatistics

interface StatisticsRepository {

    suspend fun getPlayerStatistics(): PlayerStatistics
}