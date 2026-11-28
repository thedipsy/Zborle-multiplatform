package mk.ukim.finki.zborle.core.data.network

/**
 * Defines API endpoint paths used for backend communication.
 */
object ApiEndpoints {

    private const val BASE = "api"

    /** Endpoint for managing the authenticated user's profile. */
    const val USER = "$BASE/users/me"

    /** Endpoint for daily game operations. */
    const val GAME = "$BASE/game/"

    /** Endpoint for retrieving user statistics. */
    const val STATISTICS = "$BASE/statistics"

    /** Endpoint for registering user's device. */
    const val USER_DEVICE = "${BASE}/users/me/devices/"
}