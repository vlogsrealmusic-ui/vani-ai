package com.vaniai.ui

import android.app.Activity
import android.net.Uri
import android.os.Bundle
import android.widget.VideoView
import com.vaniai.core.EntryVideoManager

class IntroActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val status = EntryVideoManager.canPlayEntryVideo(
            hasMediaPermission = true,
            voiceLockVerified = true
        )

        if (status != "READY: PLAY_ENTRY_VIDEO") {
            finish()
            return
        }

        val videoView = VideoView(this)
        setContentView(videoView)

        val resId = resources.getIdentifier("entry_video", "raw", packageName)
        if (resId != 0) {
            val uri = Uri.parse("android.resource://$packageName/$resId")
            videoView.setVideoURI(uri)
            videoView.setOnCompletionListener {
                EntryVideoManager.markCompleted()
                finish()
            }
            videoView.start()
        } else {
            finish()
        }
    }
}
