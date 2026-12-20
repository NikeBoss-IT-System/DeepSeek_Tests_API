package com.aistyle.aistyleswitch

import androidx.compose.ui.graphics.Color

data class ThemeSpec(
    val id: String,
    val title: String,
    val primary: Color,
    val secondary: Color,
    val background: Color,
    val accent: Color,
    val animationStyle: AnimStyle
)

enum class AnimStyle { WAVES, ORB, GRADIENT, PARTICLES, PULSE }

object ThemeCatalog {
    val presets: List<ThemeSpec> = listOf(
        ThemeSpec("DeepSeek", "DeepSeek", Color(0xFF4D6BFE), Color(0xFF00D4FF), Color(0xFF050814), Color(0xFF7C93FF), AnimStyle.WAVES),
        ThemeSpec("OpenAI", "OpenAI", Color(0xFF10A37F), Color(0xFF0E8A6B), Color(0xFF0A0A0A), Color(0xFF7DF5D0), AnimStyle.ORB),
        ThemeSpec("Gemini", "Google Gemini", Color(0xFF4285F4), Color(0xFF9B72CB), Color(0xFF0B1020), Color(0xFF34A853), AnimStyle.GRADIENT),
        ThemeSpec("Groq", "Groq", Color(0xFFF55036), Color(0xFFFFB86B), Color(0xFF140A08), Color(0xFFFF8A65), AnimStyle.PARTICLES),
        ThemeSpec("Anthropic", "Anthropic / Claude", Color(0xFFD97757), Color(0xFFCC785C), Color(0xFF141210), Color(0xFFF0E6DF), AnimStyle.PULSE),
        ThemeSpec("Grok", "xAI Grok", Color(0xFF00E5FF), Color(0xFF7C4DFF), Color(0xFF000000), Color(0xFF00B8D4), AnimStyle.WAVES),
        ThemeSpec("Mistral", "Mistral", Color(0xFFFF7005), Color(0xFFFFD800), Color(0xFF120C04), Color(0xFFFF9E2A), AnimStyle.GRADIENT),
        ThemeSpec("Perplexity", "Perplexity", Color(0xFF20B8CD), Color(0xFF0E7C8A), Color(0xFF041418), Color(0xFF7FF0FF), AnimStyle.ORB)
    )

    fun byId(id: String): ThemeSpec =
        presets.firstOrNull { it.id == id } ?: presets.first()

    fun custom(name: String, c1: Int, c2: Int): ThemeSpec =
        ThemeSpec(
            id = "custom:$name",
            title = name.ifBlank { "Custom AI" },
            primary = Color(c1),
            secondary = Color(c2),
            background = Color(0xFF0A0A0A),
            accent = Color(c2),
            animationStyle = AnimStyle.GRADIENT
        )
}
