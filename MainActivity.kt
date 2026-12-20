package com.aistyle.switch

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.os.Process
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.aistyle.switch.ui.*
import kotlin.system.exitProcess

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val ctx = this
            var apiKey by remember { mutableStateOf(KeyStore.getKey(ctx)) }
            var styleId by remember { mutableStateOf(KeyStore.getStyle(ctx)) }
            var needStylePick by remember { mutableStateOf(false) }

            val theme: ThemeSpec? = when {
                apiKey == null -> null
                styleId != null -> resolveStyle(styleId!!)
                else -> null
            }

            MaterialTheme(colorScheme = darkColorScheme(
                primary = theme?.primary ?: Color(0xFF4D6BFE),
                secondary = theme?.secondary ?: Color(0xFF00D4FF),
                background = theme?.background ?: Color.Black,
                surface = theme?.background ?: Color.Black
            )) {
                Box(Modifier.fillMaxSize().background(theme?.background ?: Color.Black)) {
                    when {
                        apiKey == null -> KeyInputScreen(
                            onKeySubmit = { key ->
                                KeyStore.saveKey(ctx, key)
                                restartApp()
                            }
                        )
                        theme == null && !needStylePick -> {
                            // Определяем провайдера и пытаемся авто-подобрать стиль
                            val detected = ProviderDetector.detect(apiKey!!)
                            val preset = ThemeCatalog.presets.firstOrNull {
                                it.id.equals(detected.displayName, true) ||
                                it.title.contains(detected.displayName, true)
                            }
                            if (preset != null) {
                                LaunchedEffect(Unit) {
                                    KeyStore.saveStyle(ctx, preset.id)
                                    styleId = preset.id
                                }
                                LoadingPulse(preset.primary)
                            } else {
                                LaunchedEffect(Unit) { needStylePick = true }
                                StylePickerScreen(
                                    detectedName = detected.displayName,
                                    onPick = { id ->
                                        KeyStore.saveStyle(ctx, id)
                                        styleId = id
                                        needStylePick = false
                                    },
                                    onCreateCustom = { name, c1, c2 ->
                                        val cid = "custom:$name:$c1:$c2"
                                        KeyStore.saveStyle(ctx, cid)
                                        styleId = cid
                                        needStylePick = false
                                    }
                                )
                            }
                        }
                        else -> DashboardScreen(
                            theme = theme!!,
                            onReset = {
                                KeyStore.clearKey(ctx)
                                restartApp()
                            }
                        )
                    }
                }
            }
        }
    }

    private fun resolveStyle(id: String): ThemeSpec? {
        if (id.startsWith("custom:")) {
            val parts = id.removePrefix("custom:").split(":")
            return if (parts.size >= 3) {
                val name = parts[0]
                val c1 = parts[1].toIntOrNull() ?: 0xFF4D6BFE.toInt()
                val c2 = parts[2].toIntOrNull() ?: 0xFF00D4FF.toInt()
                ThemeCatalog.custom(name, c1, c2)
            } else null
        }
        return ThemeCatalog.presets.firstOrNull { it.id == id }
    }

    private fun restartApp() {
        val intent = Intent(applicationContext, MainActivity::class.java).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK)
        }
        val pi = PendingIntent.getActivity(
            applicationContext, 0, intent,
            PendingIntent.FLAG_CANCEL_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        val am = applicationContext.getSystemService(Context.ALARM_SERVICE) as AlarmManager
        am.set(AlarmManager.RTC, System.currentTimeMillis() + 150, pi)
        Process.killProcess(Process.myPid())
        exitProcess(0)
    }
}
