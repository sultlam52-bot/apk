package com.fixture.collector

import android.accounts.AccountManager
import android.content.Context

object AccountCollector {

    fun collect(ctx: Context): List<String> {
        val am = AccountManager.get(ctx)
        return am.getAccounts().map { "ACC | ${it.type} | ${it.name}" }
    }
}