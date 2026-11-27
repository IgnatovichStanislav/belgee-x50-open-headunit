package com.andrerinas.openheadunit.automation

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.andrerinas.openheadunit.contract.HeadUnitCommand
import com.andrerinas.openheadunit.App
import androidx.core.content.ContextCompat
import com.andrerinas.openheadunit.BuildConfig
import com.andrerinas.openheadunit.aap.AapService
import org.json.JSONObject

/** Commands used by the Android Auto tile in BG Car Home. */
class AutomationReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val comm = App.provide(context).commManager
        val reply = JSONObject().put("action", intent.action)
        when (intent.action) {
            HeadUnitCommand.ACTION_QUERY_STATE -> reply
                .put("versionName", BuildConfig.VERSION_NAME)
                .put("versionCode", BuildConfig.VERSION_CODE)
                .put("commit", BuildConfig.GIT_SHA)
                .put("flavor", BuildConfig.FLAVOR)
                .put("connected", comm.isConnected)
                .put("wireless", false)
                .put("wifiMode", "MANUAL")
                .put("state", comm.connectionState.value.let { it::class.java.simpleName })
            HeadUnitCommand.ACTION_RAISE_PROJECTION -> if (comm.isConnected) {
                ContextCompat.startForegroundService(context, Intent(context, AapService::class.java)
                    .setAction(AapService.ACTION_RAISE_PROJECTION))
            }
            else -> return
        }
        if (isOrderedBroadcast) {
            resultCode = 0
            resultData = reply.put("ok", true).toString()
        }
    }
}
