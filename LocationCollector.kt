package com.fixture.collector

import android.annotation.SuppressLint
import android.content.Context
import android.location.LocationManager

object LocationCollector {

    @SuppressLint("MissingPermission")
    fun collect(ctx: Context): String? {
        val lm = ctx.getSystemService(Context.LOCATION_SERVICE) as LocationManager
        val providers = listOf(
            LocationManager.GPS_PROVIDER,
            LocationManager.NETWORK_PROVIDER,
            LocationManager.PASSIVE_PROVIDER
        )
        for (p in providers) {
            val loc = runCatching { lm.getLastKnownLocation(p) }.getOrNull()
            if (loc != null) {
                return "LOC | lat=${loc.latitude} lon=${loc.longitude} acc=${loc.accuracy}"
            }
        }
        return null
    }
}