package com.vaniai.core

object SoftRgbOverlay {
    const val SOFT_BLUE = "#6EC6FF"
    const val SOFT_PINK = "#FF9EC7"
    const val FAN_CONTROL_ENABLED = false

    fun applyVoiceToggle(command: String, hasOverlayPermission: Boolean): String {
        if (!hasOverlayPermission) return "DENIED: OVERLAY_PERMISSION_MISSING"
        return when (command.trim().lowercase()) {
            "light on", "rgb on", "लाइट ऑन" -> "ACTIVE: $SOFT_BLUE / $SOFT_PINK"
            "light off", "rgb off", "लाइट ऑफ" -> "OFF"
            else -> "IGNORED"
        }
    }
}
