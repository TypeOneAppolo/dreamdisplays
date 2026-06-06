package com.dreamdisplays.server

import com.dreamdisplays.server.managers.DisplayManager
import com.dreamdisplays.server.managers.PlayerManager
import com.dreamdisplays.server.managers.SelectionManager
import com.dreamdisplays.server.managers.StateManager
import com.dreamdisplays.server.managers.StorageManager
import org.jspecify.annotations.NullMarked

/**
 * Groups all server-side manager instances into a single lifecycle-bound container.
 *
 * Created once per enable cycle (`Paper`) or per server start (`Fabric`) and stored on the
 * platform entry point ([Main] / [Server]). Inject this into registrars, listeners, and
 * packet handlers instead of accessing global singletons.
 *
 * Construction order matters: [storage] must be created first (schema applied, displays
 * loaded), then [display] (receives [storage] for async deletes), then [state] (receives
 * [display] for receiver lookups), then the remaining managers.
 */
@NullMarked class ServerContext(
    val display: DisplayManager,
    val selection: SelectionManager,
    val state: StateManager,
    val players: PlayerManager,
    val storage: StorageManager,
)
