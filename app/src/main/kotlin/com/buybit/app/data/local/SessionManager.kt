package com.buybit.app.data.local

import android.content.Context
import android.content.SharedPreferences

class SessionManager(context: Context) {
    private val prefs: SharedPreferences = context.getSharedPreferences("BuyBitSession", Context.MODE_PRIVATE)

    companion object {
        private const val KEY_USER_ROLE = "user_role"
        private const val KEY_IS_LOGGED_IN = "is_logged_in"
    }

    var userRole: String
        get() = prefs.getString(KEY_USER_ROLE, "BUYER") ?: "BUYER"
        set(value) = prefs.edit().putString(KEY_USER_ROLE, value).apply()

    var isLoggedIn: Boolean
        get() = prefs.getBoolean(KEY_IS_LOGGED_IN, false)
        set(value) = prefs.edit().putBoolean(KEY_IS_LOGGED_IN, value).apply()

    fun clearSession() {
        prefs.edit().clear().apply()
    }
}
