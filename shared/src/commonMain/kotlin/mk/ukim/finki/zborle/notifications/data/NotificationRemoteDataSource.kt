package mk.ukim.finki.zborle.notifications.data

import io.ktor.client.HttpClient
import io.ktor.client.request.delete
import io.ktor.client.request.put
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType
import mk.ukim.finki.zborle.core.data.network.ApiEndpoints

/**
 * Remote implementation of [NotificationDataSource] responsible for
 * communicating with the backend to manage device registrations
 * for push notifications.
 *
 * @property httpClient HTTP client used to perform API requests.
 */
class NotificationRemoteDataSource(
    private val httpClient: HttpClient,
) : NotificationDataSource {

    /**
     * Registers a device with the backend for push notifications.
     *
     * @param deviceId Unique identifier of the device to register.
     * @param installationId Firebase installation ID associated with the app installation.
     */
    override suspend fun registerDevice(
        deviceId: String,
        installationId: String
    ) {
        httpClient.put("${ApiEndpoints.USER_DEVICE}$deviceId") {
            contentType(ContentType.Application.Json)
            setBody(RegisterDeviceRequest(installationId = installationId))
        }
    }

    /**
     * Removes the device registration from the backend, preventing it
     * from receiving push notifications.
     *
     * @param deviceId Unique identifier of the device to unregister.
     */
    override suspend fun unregisterDevice(deviceId: String) {
        httpClient.delete("${ApiEndpoints.USER_DEVICE}$deviceId")
    }
}