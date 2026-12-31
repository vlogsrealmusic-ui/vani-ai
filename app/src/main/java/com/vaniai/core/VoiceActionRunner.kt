package com.vaniai.core

object VoiceActionRunner {
    fun execute(
        command: String,
        action: String,
        enrolled: Boolean,
        speakerMatched: Boolean,
        grantedPermissions: Set<String>
    ): String {
        if (!VoiceLockManager.shouldAcceptCommand(enrolled, speakerMatched)) {
            return "BLOCKED: VOICE_LOCK_MISMATCH"
        }
        if (!PermissionGate.canRun(action, grantedPermissions)) {
            return "BLOCKED: MISSING_PERMISSION ($action)"
        }
        return "ALLOWED: ${command.trim()} -> $action"
    }
}
