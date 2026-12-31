package com.vaniai.core

object FloatingBubbleManager {
    private var visible = false
    private var lastPosition = "RIGHT_MID"

    fun show(hasOverlayPermission: Boolean): String {
        if (!PermissionGate.canRun("floating_bubble", if (hasOverlayPermission) setOf("OVERLAY") else emptySet())) {
            return "BLOCKED: OVERLAY_PERMISSION_MISSING"
        }
        visible = true
        return "BUBBLE_SHOWN ($lastPosition)"
    }

    fun dismiss(savePosition: String = lastPosition): String {
        lastPosition = savePosition
        visible = false
        return "BUBBLE_DISMISSED"
    }

    fun restore(): String {
        visible = true
        return "BUBBLE_RESTORED ($lastPosition)"
    }
}
