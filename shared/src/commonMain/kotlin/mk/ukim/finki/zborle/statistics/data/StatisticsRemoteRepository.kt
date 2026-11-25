package mk.ukim.finki.zborle.statistics.data

import mk.ukim.finki.zborle.statistics.data.mappers.PlayerStatisticsMapper
import mk.ukim.finki.zborle.statistics.domain.StatisticsRepository

/**
 * Remote implementation of [StatisticsRepository] for retrieving player statistics.
 *
 * @param dataSource Data source responsible for fetching statistics from the backend.
 * @param playerStatisticsMapper Maps statistics DTOs to domain models.
 */
class StatisticsRemoteRepository(
    private val dataSource: StatisticsDataSource,
    private val playerStatisticsMapper: PlayerStatisticsMapper,
) : StatisticsRepository {

    /**
     * Retrieves and maps the authenticated player's statistics.
     *
     * @return Player statistics mapped to the domain model.
     */
    override suspend fun getPlayerStatistics() =
        dataSource.getStatistics().let(playerStatisticsMapper::fromDto)
}