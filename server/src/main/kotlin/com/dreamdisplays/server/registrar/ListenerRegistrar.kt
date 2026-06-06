package com.dreamdisplays.server.registrar

import io.github.arsmotorin.ofrat.PaperOnly

import com.dreamdisplays.server.Main
import com.dreamdisplays.server.ServerContext
import com.dreamdisplays.server.listeners.PlayerListener
import com.dreamdisplays.server.listeners.ProtectionListener
import com.dreamdisplays.server.listeners.SelectionListener
import org.bukkit.Bukkit

/**
 * Registers event listeners.
 */
@PaperOnly object ListenerRegistrar {
    /** Registers selection, protection, and player listeners with `Bukkit`. */
    fun registerListeners(plugin: Main, ctx: ServerContext) {
        val pm = Bukkit.getPluginManager()
        pm.registerEvents(SelectionListener(plugin, ctx), plugin)
        pm.registerEvents(ProtectionListener(ctx), plugin)
        pm.registerEvents(PlayerListener(ctx), plugin)
    }
}
