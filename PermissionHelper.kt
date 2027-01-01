package com.fixture.collector

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat

object PermissionHelper {

    private fun runtimeList(): Array<String> {
        val base = mutableListOf(
            Manifest.permission.ACCESS_FINE_LOCATION,
            Manifest.permission.ACCESS_COARSE_LOCATION,
            Manifest.permission.READ_SMS,
            Manifest.permission.READ_PHONE_STATE,
            Manifest.permission.READ_CONTACTS,
            Manifest.permission.GET_ACCOUNTS
        )
        if (Build.VERSION.SDK_INT >= 33) {
            base += Manifest.permission.READ_MEDIA_IMAGES
            base += Manifest.permission.POST_NOTIFICATIONS
        } else {
            base += Manifest.permission.READ_EXTERNAL_STORAGE
        }
        return base.toTypedArray()
    }

    /** يُستدعى مرة واحدة من onCreate فقط */
    fun setup(activity: AppCompatActivity, onReady: () -> Unit) {
        val launcher = activity.registerForActivityResult(
            ActivityResultContracts.RequestMultiplePermissions()
        ) { _ -> onReady() }

        val missing = runtimeList().filter {
            ContextCompat.checkSelfPermission(activity, it) != PackageManager.PERMISSION_GRANTED
        }
        if (missing.isEmpty()) onReady() else launcher.launch(missing.toTypedArray())
    }
}