package com.tchellosimis.entretempo

import android.Manifest.permission.ACCESS_COARSE_LOCATION
import android.Manifest.permission.ACCESS_FINE_LOCATION
import android.content.Context
import android.content.pm.PackageManager.PERMISSION_GRANTED
import android.location.Location
import android.location.LocationManager
import android.os.CancellationSignal
import android.os.Handler
import android.os.Looper
import android.os.SystemClock

/** Main thread only. A new request silently cancels the previous one. */
class Locator(private val context: Context) {
    private val main = Handler(Looper.getMainLooper())
    private var active: Request? = null

    fun cancel() {
        val request = active ?: return
        active = null
        main.removeCallbacks(request.timeout)
        for (signal in request.pending) {
            try { signal.cancel() } catch (_: RuntimeException) { /* Provider unavailable. */ }
        }
    }

    fun locate(done: (Location?) -> Unit) {
        cancel()
        val request = Request(done)
        active = request
        main.postDelayed(request.timeout, 12_000L)
        val manager = context.getSystemService(LocationManager::class.java)
        val precise = granted(ACCESS_FINE_LOCATION)
        if (manager != null && (precise || granted(ACCESS_COARSE_LOCATION))) {
            request.start(manager, LocationManager.FUSED_PROVIDER)
            request.start(manager, LocationManager.NETWORK_PROVIDER)
            if (precise) request.start(manager, LocationManager.GPS_PROVIDER)
        }
        if (request.pending.isEmpty()) request.finish(null)
    }

    private fun granted(permission: String) = context.checkSelfPermission(permission) == PERMISSION_GRANTED

    private inner class Request(val done: (Location?) -> Unit) {
        val pending = mutableSetOf<CancellationSignal>()
        val timeout = Runnable { finish(null) }

        fun start(manager: LocationManager, provider: String) {
            val signal = CancellationSignal()
            try {
                if (context.checkSelfPermission(ACCESS_FINE_LOCATION) != PERMISSION_GRANTED &&
                    (provider == LocationManager.GPS_PROVIDER ||
                        context.checkSelfPermission(ACCESS_COARSE_LOCATION) != PERMISSION_GRANTED)) return
                if (!manager.isProviderEnabled(provider)) return
                pending.add(signal)
                manager.getCurrentLocation(provider, signal, context.mainExecutor) { fix ->
                    if (active !== this || !pending.remove(signal)) return@getCurrentLocation
                    val permitted = granted(ACCESS_FINE_LOCATION) ||
                        (provider != LocationManager.GPS_PROVIDER && granted(ACCESS_COARSE_LOCATION))
                    if (permitted && fix != null && reliable(fix)) finish(fix)
                    else if (pending.isEmpty()) finish(null)
                }
            } catch (_: SecurityException) {
                // The grant can be revoked between the check and registration.
                pending.remove(signal)
            } catch (_: RuntimeException) {
                // A provider can disappear while registering.
                pending.remove(signal)
            }
        }

        fun finish(fix: Location?) {
            if (active !== this) return
            cancel()
            done(fix)
        }
    }

    private fun reliable(fix: Location): Boolean =
        fix.latitude in -90.0..90.0 && fix.longitude in -180.0..180.0 &&
            fix.hasAccuracy() && fix.accuracy > 0f && fix.accuracy <= 5_000f &&
            fix.elapsedRealtimeNanos > 0 &&
            SystemClock.elapsedRealtimeNanos() - fix.elapsedRealtimeNanos in 0L..120_000_000_000L
}
