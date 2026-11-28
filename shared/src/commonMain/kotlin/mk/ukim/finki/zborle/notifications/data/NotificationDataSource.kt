package mk.ukim.finki.zborle.notifications.data

/**
 * Defines the remote data operations for managing device registrations
 * for push notifications.
 */
interface NotificationDataSource {


    /**
     * Registers a device with the backend to receive push notifications.
     *
     * @param deviceId Unique identifier of the device.
     * @param installationId Firebase installation ID associated with the app installation.
     */
    suspend fun registerDevice(
        deviceId: String,
        installationId: String
    )

    /**
     * Unregisters a device from receiving push notifications.
     *
     * @param deviceId Unique identifier of the device to unregister.
     */
    suspend fun unregisterDevice(deviceId: String)
}