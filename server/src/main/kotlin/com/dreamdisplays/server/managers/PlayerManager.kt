package com.dreamdisplays.server.managers

import org.semver4j.Semver
import io.github.arsmotorin.ofrat.*
import net.minecraft.server.level.ServerPlayer
import org.bukkit.entity.Player
import org.jspecify.annotations.NullMarked
import java.util.*
import java.util.concurrent.ConcurrentHashMap

/**
 * Tracks per-player state: reported mod version, notification flags, and whether
 * displays are enabled for each connected player.
 */
@NullMarked class PlayerManager : IPlayerManager {
    private val versions: MutableMap<UUID, Semver?> = ConcurrentHashMap()
    private val modUpdateNotified: MutableSet<UUID> = ConcurrentHashMap.newKeySet()
    private val pluginUpdateNotified: MutableSet<UUID> = ConcurrentHashMap.newKeySet()
    private val modRequiredNotified: MutableSet<UUID> = ConcurrentHashMap.newKeySet()
    private val displaysDisabled: MutableSet<UUID> = ConcurrentHashMap.newKeySet()

    /** Records the mod [version] reported by the player identified by [uuid] for compatibility checks. */
    override fun setVersion(uuid: UUID, version: Semver?) {
        versions[uuid] = version
    }

    /** Records the mod [version] reported by [player] for compatibility checks. */
    @PaperOnly fun setVersion(player: Player, version: Semver?) = setVersion(player.uniqueId, version)

    /** Records the mod [version] reported by [player] for compatibility checks. */
    @FabricOnly fun setVersion(player: ServerPlayer, version: Semver?) = setVersion(player.uuid, version)

    /** Drops all cached per-player state on disconnect. */
    override fun removePlayer(uuid: UUID) {
        versions.remove(uuid)
        modUpdateNotified.remove(uuid)
        pluginUpdateNotified.remove(uuid)
        modRequiredNotified.remove(uuid)
        displaysDisabled.remove(uuid)
    }

    /** Drops all cached per-player state when [player] disconnects. */
    @PaperOnly fun removeVersion(player: Player) = removePlayer(player.uniqueId)

    /** Drops all cached per-player state when [player] disconnects. */
    @FabricOnly fun removeVersion(player: ServerPlayer) = removePlayer(player.uuid)

    /** Returns a defensive copy of the per-player version map. */
    override fun getVersions(): Map<UUID, Semver?> = HashMap(versions)

    /** Returns the mod version reported by the player identified by [uuid], or null if not reported. */
    override fun getVersion(uuid: UUID): Semver? = versions[uuid]

    /** Returns the mod version reported by [player], or null if none was reported. */
    @PaperOnly fun getVersion(player: Player): Semver? = getVersion(player.uniqueId)

    /** Returns the mod version reported by [player], or null if none was reported. */
    @FabricOnly fun getVersion(player: ServerPlayer): Semver? = getVersion(player.uuid)

    /** Returns true if the player identified by [uuid] has already been informed about a mod update. */
    override fun hasBeenNotifiedAboutModUpdate(uuid: UUID): Boolean = uuid in modUpdateNotified

    /** Returns true if [player] has already been informed about a mod update. */
    @PaperOnly fun hasBeenNotifiedAboutModUpdate(player: Player): Boolean =
        hasBeenNotifiedAboutModUpdate(player.uniqueId)

    /** Returns true if [player] has already been informed about a mod update. */
    @FabricOnly fun hasBeenNotifiedAboutModUpdate(player: ServerPlayer): Boolean =
        hasBeenNotifiedAboutModUpdate(player.uuid)

    /** Marks whether the player identified by [uuid] has been notified about a mod update. */
    override fun setModUpdateNotified(uuid: UUID, notified: Boolean) {
        if (notified) modUpdateNotified.add(uuid) else modUpdateNotified.remove(uuid)
    }

    /** Marks whether [player] has been notified about a mod update. */
    @PaperOnly fun setModUpdateNotified(player: Player, notified: Boolean) =
        setModUpdateNotified(player.uniqueId, notified)

    /** Marks whether [player] has been notified about a mod update. */
    @FabricOnly fun setModUpdateNotified(player: ServerPlayer, notified: Boolean) =
        setModUpdateNotified(player.uuid, notified)

    /** Returns true if the player identified by [uuid] has already been informed about a plugin update. */
    override fun hasBeenNotifiedAboutPluginUpdate(uuid: UUID): Boolean = uuid in pluginUpdateNotified

    /** Returns true if [player] has already been informed about a plugin update. */
    @PaperOnly fun hasBeenNotifiedAboutPluginUpdate(player: Player): Boolean =
        hasBeenNotifiedAboutPluginUpdate(player.uniqueId)

    /** Returns true if [player] has already been informed about a plugin update. */
    @FabricOnly fun hasBeenNotifiedAboutPluginUpdate(player: ServerPlayer): Boolean =
        hasBeenNotifiedAboutPluginUpdate(player.uuid)

    /** Marks whether the player identified by [uuid] has been notified about a plugin update. */
    override fun setPluginUpdateNotified(uuid: UUID, notified: Boolean) {
        if (notified) pluginUpdateNotified.add(uuid) else pluginUpdateNotified.remove(uuid)
    }

    /** Marks whether [player] has been notified about a plugin update. */
    @PaperOnly fun setPluginUpdateNotified(player: Player, notified: Boolean) =
        setPluginUpdateNotified(player.uniqueId, notified)

    /** Marks whether [player] has been notified about a plugin update. */
    @FabricOnly fun setPluginUpdateNotified(player: ServerPlayer, notified: Boolean) =
        setPluginUpdateNotified(player.uuid, notified)

    /** Returns true if the player identified by [uuid] has already been told the mod is required. */
    override fun hasBeenNotifiedAboutModRequired(uuid: UUID): Boolean = uuid in modRequiredNotified

    /** Returns true if [player] has already been informed that the mod is required. */
    @PaperOnly fun hasBeenNotifiedAboutModRequired(player: Player): Boolean =
        hasBeenNotifiedAboutModRequired(player.uniqueId)

    /** Returns true if [player] has already been informed that the mod is required. */
    @FabricOnly fun hasBeenNotifiedAboutModRequired(player: ServerPlayer): Boolean =
        hasBeenNotifiedAboutModRequired(player.uuid)

    /** Marks whether the player identified by [uuid] has been notified that the mod is required. */
    override fun setModRequiredNotified(uuid: UUID, notified: Boolean) {
        if (notified) modRequiredNotified.add(uuid) else modRequiredNotified.remove(uuid)
    }

    /** Marks whether [player] has been notified that the mod is required. */
    @PaperOnly fun setModRequiredNotified(player: Player, notified: Boolean) =
        setModRequiredNotified(player.uniqueId, notified)

    /** Marks whether [player] has been notified that the mod is required. */
    @FabricOnly fun setModRequiredNotified(player: ServerPlayer, notified: Boolean) =
        setModRequiredNotified(player.uuid, notified)

    /** Sets whether display rendering is enabled for the player identified by [uuid]. */
    override fun setDisplaysEnabled(uuid: UUID, enabled: Boolean) {
        if (enabled) displaysDisabled.remove(uuid) else displaysDisabled.add(uuid)
    }

    /** Sets whether display rendering is enabled for [player]. */
    @PaperOnly fun setDisplaysEnabled(player: Player, enabled: Boolean) =
        setDisplaysEnabled(player.uniqueId, enabled)

    /** Sets whether display rendering is enabled for [player]. */
    @FabricOnly fun setDisplaysEnabled(player: ServerPlayer, enabled: Boolean) =
        setDisplaysEnabled(player.uuid, enabled)

    /** Returns true when display rendering is enabled for the player identified by [uuid]. */
    override fun isDisplaysEnabled(uuid: UUID): Boolean = uuid !in displaysDisabled

    /** Returns true when display rendering is enabled for [player]. */
    @PaperOnly fun isDisplaysEnabled(player: Player): Boolean = isDisplaysEnabled(player.uniqueId)

    /** Returns true when display rendering is enabled for [player]. */
    @FabricOnly fun isDisplaysEnabled(player: ServerPlayer): Boolean = isDisplaysEnabled(player.uuid)
}
