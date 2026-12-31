package com.vaniai.core

object VoiceLockManager {
    const val REQUIRED_ENROLLMENT_MS = 10_000L

    fun canEnroll(durationMs: Long): Boolean = durationMs >= REQUIRED_ENROLLMENT_MS

    fun shouldAcceptCommand(enrolled: Boolean, speakerMatched: Boolean): Boolean =
        enrolled && speakerMatched
}
