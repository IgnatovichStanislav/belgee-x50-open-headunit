package com.andrerinas.openheadunit.app

import android.app.Activity
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.hardware.usb.UsbManager
import android.os.Bundle
import androidx.core.content.ContextCompat
import com.andrerinas.openheadunit.aap.AapService
import com.andrerinas.openheadunit.utils.DeviceIntent
import com.andrerinas.openheadunit.connection.usb.UsbDeviceCompat

class WiredUsbReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        if (AapService.instance != null) return
        val usb = UsbDeviceCompat.usbManager(context) ?: return
        val candidates = when (intent.action) {
            Intent.ACTION_BOOT_COMPLETED -> usb.deviceList.values
            UsbManager.ACTION_USB_DEVICE_ATTACHED -> listOf(DeviceIntent(intent).device ?: return)
            else -> return
        }
        if (candidates.none { UsbDeviceCompat.isConnectable(context, it) }) return
        val check = Intent(context, AapService::class.java).setAction(AapService.ACTION_CHECK_USB)
        ContextCompat.startForegroundService(context, check)
    }
}

class ReturnToCarHomeActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        finish()
    }
}
