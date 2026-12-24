package com.kiaashkan.editnote

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.kiaashkan.editnote.data.Reminders

/**
 * Re-arms note reminders after a reboot (item 110): alarms do
 * not survive a restart, so every stored reminder is scheduled
 * again; ones whose time passed while the phone was off are
 * dropped by [Reminders.rescheduleAll]. Audit High #6: the same
 * re-arm must happen after an app update (MY_PACKAGE_REPLACED
 * clears alarms too) and after clock/timezone changes (the
 * stored trigger is wall-clock time).
 */
class BootReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        when (intent.action) {
            Intent.ACTION_BOOT_COMPLETED,
            Intent.ACTION_MY_PACKAGE_REPLACED,
            Intent.ACTION_TIME_CHANGED,
            Intent.ACTION_TIMEZONE_CHANGED ->
                Reminders.rescheduleAll(context)
        }
    }
}
