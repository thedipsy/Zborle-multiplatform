package mk.ukim.finki.zborle.game.domain

interface StatisticsRepository {


    suspend fun getUserStatistics()
}