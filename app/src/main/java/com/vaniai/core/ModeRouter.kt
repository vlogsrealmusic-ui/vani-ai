package com.vaniai.core

enum class VaniMode {
    NORMAL, CREATIVE, FOCUS, HUSBAND, COMPANION, GIRLFRIEND, DOST
}

object ModeRouter {
    fun resolve(input: String): VaniMode = when (input.trim().lowercase()) {
        "husband", "पति" -> VaniMode.HUSBAND
        "dost", "दोस्त", "yaar" -> VaniMode.DOST
        "gf", "girlfriend" -> VaniMode.GIRLFRIEND
        "focus", "tech" -> VaniMode.FOCUS
        "studio", "creative" -> VaniMode.CREATIVE
        else -> VaniMode.NORMAL
    }

    fun usesMaleVoice(mode: VaniMode): Boolean =
        mode == VaniMode.HUSBAND || mode == VaniMode.DOST
}
