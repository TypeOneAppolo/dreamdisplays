package com.dreamdisplays.server.managers

import org.semver4j.Semver
import java.util.UUID

/**
 * Contract for per-player state tracking.
 *
 * All methods operate on raw [UUID] so the interface has no dependency on `Bukkit` or `Fabric` types.
 * Platform-specific overloads live in [PlayerManager] as extension-style methods.
 *
 * Implemented by [PlayerManager]. Extract this interface in tests to substitute a fake state store.
 */
interface IPlayerManager {
    /** Records the mod [version] reported by the player identified by [uuid]. */
    fun setVersion(uuid: UUID, version: Semver?)

    /** Drops all cached per-player state when the player identified by [uuid] disconnects. */
    fun removePlayer(uuid: UUID)

    /** Returns a defensive copy of the per-player version map. */
    fun getVersions(): Map<UUID, Semver?>

    /** Returns the mod version reported by the player identified by [uuid], or null if not reported. */
    fun getVersion(uuid: UUID): Semver?

    /** Returns true if the player identified by [uuid] has already been informed about a mod update. */
    fun hasBeenNotifiedAboutModUpdate(uuid: UUID): Boolean

    /** Marks whether the player identified by [uuid] has been notified about a mod update. */
    fun setModUpdateNotified(uuid: UUID, notified: Boolean)

    /** Returns true if the player identified by [uuid] has already been informed about a plugin update. */
    fun hasBeenNotifiedAboutPluginUpdate(uuid: UUID): Boolean

    /** Marks whether the player identified by [uuid] has been notified about a plugin update. */
    fun setPluginUpdateNotified(uuid: UUID, notified: Boolean)

    /** Returns true if the player identified by [uuid] has already been told the mod is required. */
    fun hasBeenNotifiedAboutModRequired(uuid: UUID): Boolean

    /** Marks whether the player identified by [uuid] has been notified that the mod is required. */
    fun setModRequiredNotified(uuid: UUID, notified: Boolean)

    /** Sets whether display rendering is enabled for the player identified by [uuid]. */
    fun setDisplaysEnabled(uuid: UUID, enabled: Boolean)

    /** Returns true when display rendering is enabled for the player identified by [uuid]. */
    fun isDisplaysEnabled(uuid: UUID): Boolean
}
