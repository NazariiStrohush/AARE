package net.prototux.aare.transport.wireless

import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Test

/** When AARE asks Android a second time for the car's Wi-Fi: only for one that Android can't be joining. */
class MissedWifiTest {
    private val heard = CarLook.Heard(-45)
    private val pauses = mutableListOf<Long>()
    private var looks = 0
    private var asked = 0

    /** [answeredAfterPauses]: Android joined, or the session ended, during that pause. */
    private fun watch(seen: CarLook, vararg found: CarLook, answeredAfterPauses: Int = Int.MAX_VALUE) = runBlocking {
        MissedWifi(seen = { seen }, look = { found.getOrElse(looks++) { CarLook.Silent } }, pause = { pauses += it },
            over = { pauses.size >= answeredAfterPauses }, askAgain = { asked++ }).watch()
    }

    @Test fun aNetworkThatCameUpLaterIsAskedForOnce() {
        watch(CarLook.Silent, CarLook.Silent, CarLook.Silent, heard, heard)
        assertEquals(3, looks)
        assertEquals(1, asked)
        assertEquals(listOf(MissedWifi.FIRST_LOOK_MS, MissedWifi.BETWEEN_MS, MissedWifi.BETWEEN_MS), pauses)
    }

    /** It is joining it: asking again would start that over, and a scan would only be in its way. */
    @Test fun aNetworkAndroidFoundIsLeftToIt() {
        watch(heard, heard)
        assertEquals(0, looks)
        assertEquals(0, asked)
    }

    @Test fun anAnsweredRequestEndsIt() {
        watch(CarLook.Silent, heard, answeredAfterPauses = 1)
        assertEquals("joined before the first look", 0, looks)
        watch(CarLook.Silent, CarLook.Silent, heard, answeredAfterPauses = 3)
        assertEquals("joined between two looks", 1, looks)
        assertEquals(0, asked)
    }

    /** No scan of anyone's yet: a look of its own tells. */
    @Test fun noScanUntilNowIsNotTheEnd() {
        watch(CarLook.Blind, heard)
        assertEquals(1, asked)
    }

    @Test fun withoutScansAndroidIsLeftAlone() {
        watch(CarLook.Blind, CarLook.Blind, heard)
        assertEquals(1, looks)
        assertEquals(0, asked)
    }

    @Test fun aNetworkThatNeverComesIsGivenUpOn() {
        watch(CarLook.Silent)
        assertEquals(MissedWifi.LOOKS, looks)
        assertEquals(0, asked)
    }
}
