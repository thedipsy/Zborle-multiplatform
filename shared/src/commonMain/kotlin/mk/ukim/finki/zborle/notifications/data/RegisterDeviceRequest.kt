package mk.ukim.finki.zborle.notifications.data

import kotlinx.serialization.Serializable

/**
 * Request body used to register a device for push notifications.
 *
 * @property installationId Firebase installation ID associated with the app installation.
 */
@Serializable
data class RegisterDeviceRequest(
    val installationId: String
)