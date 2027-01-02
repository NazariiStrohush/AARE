package net.prototux.aare.transport.wireless

import android.Manifest
import android.annotation.SuppressLint
import android.content.Context
import android.content.pm.PackageManager
import android.location.LocationManager
import android.net.wifi.ScanResult
import android.net.wifi.WifiManager
import android.os.SystemClock
import androidx.core.location.LocationManagerCompat
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext
import net.prototux.aare.aap.AapLog

/**
 * Looks for a car's Wi-Fi in a scan, without connecting to it: AARE's own scan where Android lets it see the results, else
 * one by the shell through Shizuku. Started by the car's Bluetooth, AARE sees none without "Allow all the time" for the
 * location. One per wait; [close] ends the helper.
 */
@Suppress("DEPRECATION") // startScan: still the only way for an app
internal class CarWifiScan(context: Context, private val log: AapLog) : AutoCloseable {
    private val context = context.applicationContext
    private val wifi = context.getSystemService(WifiManager::class.java)
    @Volatile private var shell: ShellWifi.Scanner? = null
    private var shellTried = false

    suspend fun look(ssid: String, bssid: String?): CarLook = withContext(Dispatchers.IO) {
        if (wifi?.isWifiEnabled != true) CarLook.Blind else own(ssid, bssid) ?: shell()?.look(ssid, bssid) ?: CarLook.Blind
    }

    /** What the scans of the last [withinMs] found, whoever made them, without a new one. */
    suspend fun seen(ssid: String, bssid: String?, withinMs: Long): CarLook = withContext(Dispatchers.IO) {
        val results = if (usable()) results() else emptyList()
        if (results.isEmpty()) return@withContext shell()?.seen(ssid, bssid, withinMs) ?: CarLook.Blind
        heard(results.since(SystemClock.elapsedRealtime() - withinMs), ssid, bssid) ?: CarLook.Silent
    }

    override fun close() {
        shell?.close()
        shell = null
    }

    /** Null: no results for AARE, or no new ones. */
    private suspend fun own(ssid: String, bssid: String?): CarLook? {
        val wm = wifi ?: return null
        if (!usable()) return null
        val asked = SystemClock.elapsedRealtime()
        // Refused when AARE scanned often: then what others found a moment ago will do.
        val scanning = runCatching { wm.startScan() }.getOrDefault(false)
        val since = if (scanning) asked else asked - RECENT_MS
        while (true) {
            val results = results()
            if (results.isEmpty()) return null
            val fresh = results.since(since)
            heard(fresh, ssid, bssid)?.let { return it }
            // The results come when the scan is done, those of all channels together.
            if (fresh.isNotEmpty()) return CarLook.Silent
            if (!scanning || SystemClock.elapsedRealtime() - asked >= SCAN_MAX_MS) return null
            delay(LOOK_MS)
        }
    }

    /** Whether Android may show AARE what a scan found. */
    private fun usable(): Boolean {
        val precise = context.checkSelfPermission(Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED
        val locationOn = runCatching { LocationManagerCompat.isLocationEnabled(context.getSystemService(LocationManager::class.java)) }.getOrDefault(true)
        return scanUnusable(precise, locationOn) == null
    }

    @SuppressLint("MissingPermission") // asked for in usable(), and an empty list without it
    private fun results(): List<ScanResult> = runCatching { wifi?.scanResults }.getOrNull().orEmpty()

    private fun List<ScanResult>.since(elapsedMs: Long) = filter { it.timestamp / 1_000 >= elapsedMs }

    /** Null: not among [results]. */
    private fun heard(results: List<ScanResult>, ssid: String, bssid: String?): CarLook? =
        results.filter { if (bssid != null) it.BSSID.equals(bssid, ignoreCase = true) else it.SSID == ssid }
            .map { it.level }.filter(::isSignal).maxOrNull()?.let { CarLook.Heard(it) }

    private fun shell(): ShellWifi.Scanner? {
        if (!shellTried) {
            shellTried = true
            shell = ShellWifi.scanner(context, log)
        }
        return shell
    }

    private companion object {
        const val RECENT_MS = 20_000L
        const val SCAN_MAX_MS = 8_000L
        const val LOOK_MS = 300L
    }
}
