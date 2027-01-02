package net.prototux.aare.transport.wireless

/**
 * Asks Android once more for a car's Wi-Fi that came up just after Android had looked for it.
 *
 * Android looks when it is asked, and again 10 s after each look. With the phone's screen off it puts that off further: the
 * second look came 20 s after the first, the third 40 s, and it was the last. A truck whose Wi-Fi follows its Bluetooth by a
 * few seconds was met 20 to 40 s later (December 2026, F-150 Lightning). A new request is answered at once from what a scan
 * of the last 30 s found, so AARE looks by itself and asks again when the network is there.
 *
 * A request is only dropped when Android can't be joining yet: the network was in no scan it knew of. Without a scan to go
 * by nothing changes.
 */
internal class MissedWifi(
    /** What the scans Android goes by found until now, without a new one. */
    private val seen: suspend () -> CarLook,
    /** A scan of its own. */
    private val look: suspend () -> CarLook,
    private val pause: suspend (Long) -> Unit,
    /** The request was answered, or nobody waits for it any more. */
    private val over: () -> Boolean,
    private val askAgain: () -> Unit,
) {
    suspend fun watch() {
        pause(FIRST_LOOK_MS)
        // Joined by then, mostly; or found, and being joined.
        if (over() || seen() is CarLook.Heard) return
        repeat(LOOKS) {
            if (over()) return
            when (look()) {
                CarLook.Blind -> return
                CarLook.Silent -> pause(BETWEEN_MS)
                is CarLook.Heard -> {
                    if (!over()) askAgain()
                    return
                }
            }
        }
    }

    companion object {
        /** Android's first look takes 2.4 s, and 14 of 17 joins were through after 6. */
        const val FIRST_LOOK_MS = 6_000L
        const val BETWEEN_MS = 1_000L
        /** 3.5 s each, with the pause: the time a request has. */
        const val LOOKS = 10
    }
}
