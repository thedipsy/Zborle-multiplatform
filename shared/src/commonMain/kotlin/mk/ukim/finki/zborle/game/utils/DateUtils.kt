package mk.ukim.finki.zborle.game.utils

import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime
import kotlin.time.Clock

/**
 * Retrieves the current day identifier based on the UTC date.
 *
 * @return The current day identifier as the number of days since the Unix epoch.
 */
fun getCurrentDayId(): Long =
    Clock.System.now()
        .toLocalDateTime(TimeZone.currentSystemDefault())
        .date
        .toEpochDays()