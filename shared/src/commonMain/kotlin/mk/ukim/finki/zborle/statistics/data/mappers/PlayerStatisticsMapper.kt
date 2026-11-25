package mk.ukim.finki.zborle.statistics.data.mappers

import mk.ukim.finki.zborle.statistics.data.models.PlayerStatisticsDto
import mk.ukim.finki.zborle.statistics.domain.model.PlayerStatistics

/**
 * Maps player statistics data from DTOs to domain models.
 */
class PlayerStatisticsMapper {

    /**
     * Converts a [PlayerStatisticsDto] into a [PlayerStatistics] domain model.
     *
     * @param dto Data transfer object containing player statistics.
     * @return Mapped player statistics domain model.
     */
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