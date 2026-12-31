package com.vaniai.core

object EntryVideoManager {
    private var playedOnce = false

    fun canPlayEntryVideo(
        hasMediaPermission: Boolean,
        voiceLockVerified: Boolean
    ): String {
        if (!hasMediaPermission) return "BLOCKED: MEDIA_PERMISSION_MISSING"
        if (!voiceLockVerified) return "LOCKED: VOICE_GATE_REQUIRED"
        return "READY: PLAY_ENTRY_VIDEO"
    }

    fun markCompleted(): String {
        playedOnce = true
        return "ENTRY_VIDEO_COMPLETED"
    }

    fun shouldReplayOnLaunch(forceReplay: Boolean = false): Boolean =
        forceReplay || !playedOnce
}
