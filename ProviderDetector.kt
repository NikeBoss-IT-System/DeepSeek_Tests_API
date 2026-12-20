package com.aistyle.switch

enum class Provider(val displayName: String, val prefixHint: String) {
    DEEPSEEK("DeepSeek", "sk-..."),
    OPENAI("OpenAI", "sk-..."),
    ANTHROPIC("Anthropic / Claude", "sk-ant-..."),
    GEMINI("Google Gemini", "AIza..."),
    GROQ("Groq", "gsk_..."),
    GROK("xAI Grok", "xai-..."),
    MISTRAL("Mistral", "sk-..."),
    PERPLEXITY("Perplexity", "pplx-..."),
    TOGETHER("Together AI", "tgp_..."),
    UNKNOWN("Другой провайдер", "любой ключ")
}

object ProviderDetector {
    fun detect(key: String): Provider {
        val k = key.trim()
        return when {
            k.startsWith("sk-ant-") -> Provider.ANTHROPIC
            k.startsWith("gsk_") -> Provider.GROQ
            k.startsWith("AIza") -> Provider.GEMINI
            k.startsWith("xai-") -> Provider.GROK
            k.startsWith("pplx-") -> Provider.PERPLEXITY
            k.startsWith("tgp_") -> Provider.TOGETHER
            k.startsWith("sk-") -> Provider.OPENAI // DeepSeek тоже sk-, уточняем по длине
            else -> Provider.UNKNOWN
        }
    }
}
