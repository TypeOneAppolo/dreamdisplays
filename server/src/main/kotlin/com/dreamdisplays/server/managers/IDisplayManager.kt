package com.dreamdisplays.server.managers

import com.dreamdisplays.server.datatypes.DisplayData
import java.util.UUID

/**
 * Read / write contract for the display registry.
 *
 * Implemented by [DisplayManager]. Extract this interface in tests to substitute a fake registry.
 */
interface IDisplayManager {
    /** Returns the display registered under [id], or null if none exists. */
    fun getDisplayData(id: UUID?): DisplayData?

    /** Returns a snapshot list of all currently registered displays. */
    fun getDisplays(): List<DisplayData>

    /** Bulk-registers [list] of displays loaded from storage without sending any updates. */
    fun register(list: List<DisplayData>)

    /** Removes the display referenced by [id] if it exists; no-op when absent. */
    fun delete(id: UUID)
}
