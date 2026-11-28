package mk.ukim.finki.zborle.notifications.data

import mk.ukim.finki.zborle.game.data.local.DeviceIdProvider
import mk.ukim.finki.zborle.notifications.domain.NotificationRepository

/**
 * Android implementation of [NotificationRepository] responsible for registering
 * and unregistering the current device for push notifications.
 *
 * @property remoteDataSource Data source responsible for communicating with the backend
 * to register and unregister the device.
 * @property deviceIdProvider Provides the unique identifier of the current device.
 * @property installationIdProvider Provides the Firebase installation ID used to identify
 * the app installation for push notifications.
 */
class AndroidNotificationRepository(
    private val remoteDataSource: NotificationDataSource,
    private val deviceIdProvider: DeviceIdProvider,
    private val installationIdProvider: InstallationIdProvider,
) : NotificationRepository {

    /**
     * Registers the current device with the backend for push notifications.
     *
     * Retrieves the Firebase installation ID and device ID, then sends them
     * to the backend. If the installation ID is unavailable, registration
     * is skipped.
     */
    override suspend fun registerDevice() {
        val installationId = installationIdProvider.getInstallationId() ?: return
        val deviceId = deviceIdProvider.getDeviceId()

        remoteDataSource.registerDevice(
            deviceId = deviceId,
            installationId = installationId,
        )
    }

    /**
     * Unregisters the current device from push notifications on the backend.
     *
     * Uses the current device ID to identify which device registration
     * should be removed.
     */
    override suspend fun unregisterDevice() {
        remoteDataSource.unregisterDevice(
            deviceId = deviceIdProvider.getDeviceId()
        )
    }
}