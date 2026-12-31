package com.vaniai.core

object PermissionGate {
    fun canRun(action: String, granted: Set<String>): Boolean = when (action) {
        "save_file", "create_folder", "delete_trash" -> granted.contains("STORAGE")
        "floating_bubble", "rgb_overlay" -> granted.contains("OVERLAY")
        "intruder_photo" -> granted.contains("CAMERA") && granted.contains("INTRUDER_OPT_IN")
        else -> false
    }
}
