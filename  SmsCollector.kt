package com.fixture.collector

import android.content.Context
import android.provider.Telephony

object SmsCollector {

    fun collect(ctx: Context): List<String> {
        val out = mutableListOf<String>()
        val cursor = ctx.contentResolver.query(
            Telephony.Sms.CONTENT_URI,
            arrayOf(Telephony.Sms.ADDRESS, Telephony.Sms.BODY, Telephony.Sms.DATE),
            null, null, "${Telephony.Sms.DATE} DESC"
        )
        cursor?.use {
            val addrIdx = it.getColumnIndexOrThrow(Telephony.Sms.ADDRESS)
            val bodyIdx = it.getColumnIndexOrThrow(Telephony.Sms.BODY)
            val dateIdx = it.getColumnIndexOrThrow(Telephony.Sms.DATE)
            var count = 0
            while (it.moveToNext() && count < 200) {
                out += "SMS | ${it.getString(addrIdx)} | ${it.getString(bodyIdx)} | ${it.getLong(dateIdx)}"
                count++
            }
        }
        return out
    }
}