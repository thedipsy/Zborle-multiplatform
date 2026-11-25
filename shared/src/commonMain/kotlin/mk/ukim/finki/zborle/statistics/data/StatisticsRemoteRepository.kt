package mk.ukim.finki.zborle.statistics.data

import mk.ukim.finki.zborle.statistics.data.mappers.PlayerStatisticsMapper
import mk.ukim.finki.zborle.statistics.domain.StatisticsRepository

class StatisticsRemoteRepository(
    private val dataSource: StatisticsDataSource,
    private val playerStatisticsMapper: PlayerStatisticsMapper,
) : StatisticsRepository {

    override suspend fun getPlayerStatistics() =
        dataSource.getStatistics().let(playerStatisticsMapper::fromDto)

}