package mk.ukim.finki.zborle.statistics.data

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import mk.ukim.finki.zborle.core.data.network.ApiEndpoints
import mk.ukim.finki.zborle.statistics.data.models.PlayerStatisticsDto

class StatisticsRemoteDataSource(
    private val client: HttpClient,
) : StatisticsDataSource {

    override suspend fun getStatistics(): PlayerStatisticsDto =
        client.get(ApiEndpoints.STATISTICS).body()
}

interface StatisticsDataSource {

    suspend fun getStatistics(): PlayerStatisticsDto
}