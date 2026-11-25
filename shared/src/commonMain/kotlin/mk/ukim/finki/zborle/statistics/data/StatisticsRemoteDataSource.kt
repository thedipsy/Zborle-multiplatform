package mk.ukim.finki.zborle.statistics.data

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import mk.ukim.finki.zborle.core.data.network.ApiEndpoints
import mk.ukim.finki.zborle.statistics.data.models.PlayerStatisticsDto

/**
 * Remote implementation of [StatisticsDataSource] using Ktor HTTP client.
 *
 * @param client HTTP client responsible for communicating with the backend.
 */
class StatisticsRemoteDataSource(
    private val client: HttpClient,
) : StatisticsDataSource {

    /**
     * Retrieves the authenticated player's statistics from the backend.
     *
     * @return [PlayerStatisticsDto] containing the player's statistics.
     */
    override suspend fun getStatistics(): PlayerStatisticsDto =
        client.get(ApiEndpoints.STATISTICS).body()
}