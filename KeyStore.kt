package com.aistyle.switch

import android.content.Context

object KeyStore {
    private const val PREFS = "ai_style_prefs"
    private const val KEY_API = "api_key"
    private const val KEY_STYLE = "custom_style" // "provider:DeepSeek" или "custom:Name:#RRGGBB:#RRGGBB"

    fun saveKey(ctx: Context, key: String) {
        ctx.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .edit().putString(KEY_API, key.trim()).apply()
    }

    fun getKey(ctx: Context): String? =
        ctx.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .getString(KEY_API, null)?.takeIf { it.isNotBlank() }

    fun clearKey(ctx: Context) {
        ctx.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .edit().remove(KEY_API).apply()
    }

    fun saveStyle(ctx: Context, style: String) {
        ctx.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .edit().putString(KEY_STYLE, style).apply()
    }

    fun getStyle(ctx: Context): String? =
        ctx.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .getString(KEY_STYLE, null)
}
