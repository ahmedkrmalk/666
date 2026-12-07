package com.wardiyati.plus
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.app.NotificationManager
class StopAlertReceiver : BroadcastReceiver() {
  companion object { const val ACTION_STOP = "com.wardiyati.plus.STOP_CURRENT_ALERT" }
  override fun onReceive(context: Context, intent: Intent?) {
    if (intent?.action != ACTION_STOP) return
    context.stopService(Intent(context, AlertForegroundService::class.java))
    context.getSystemService(NotificationManager::class.java).cancelAll()
    context.sendBroadcast(Intent(ACTION_STOP).setPackage(context.packageName))
  }
}
