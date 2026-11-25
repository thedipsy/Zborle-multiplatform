package mk.ukim.finki.zborle.statistics.data.mappers

import mk.ukim.finki.zborle.statistics.data.models.PlayerStatisticsDto
import mk.ukim.finki.zborle.statistics.domain.model.PlayerStatistics

class PlayerStatisticsMapper {

    fun fromDto(dto: PlayerStatisticsDto) =
        PlayerStatistics(
            gamesPlayed = dto.gamesPlayed.toString(),
            gamesWon = dto.gamesWon.toString(),
            winPercentage = "${dto.winPercentage}%",
            currentStreak = dto.currentStreak.toString(),
            maxStreak = dto.maxStreak.toString(),
            guessDistribution = dto.guessDistribution,
        )
}